<script setup lang="ts">

import {computed, onUnmounted, ref} from "vue";
import {FileTextIcon} from '@lucide/vue';

type InputFileType = "text" | "pairs";
const textFile = ref<File | null>(null);
const pairsFile = ref<File | null>(null);
const resultingFile = ref<Blob | null>(null);
const isUploading = ref(false);
const fileUrl = ref<string | null>(null);
const validationError = ref<string | null>(null);

const textFileName = computed(() => {
  return (textFile.value === null) ? "Choose your text file" : textFile.value.name;
});

const pairsFileName = computed(() => {
  return (pairsFile.value === null) ? "Choose your pairs file" : pairsFile.value.name;
});

const canUpload = computed(() => {
  return textFile.value !== null &&
      pairsFile.value !== null &&
      !isUploading.value;
});

const canDownloadFile = computed(() => {
  return fileUrl.value !== null && !isUploading.value;
});

onUnmounted(() => {
  if (fileUrl.value !== null) {
    URL.revokeObjectURL(fileUrl.value);
  }
});

function handleFileChange(type: InputFileType, event: Event) {
  if (event.target instanceof HTMLInputElement) {
    const files = event.target.files;

    validationError.value = null;

    switch (type) {
      case "text":
        if (files === null) {
          textFile.value = null;
          validationError.value = "Please select a file.";
          return;
        }

        if (files[0].name.toLocaleLowerCase().endsWith(".txt")) {
          textFile.value = files[0];
        } else {
          textFile.value = null;
          validationError.value = "File must be a .txt file.";
          return;
        }
        break;
      case "pairs":
        if (files === null) {
          pairsFile.value = null;
          validationError.value = "Please select a file.";
          return;
        }

        if (files[0].name.toLocaleLowerCase().endsWith(".txt")) {
          pairsFile.value = files[0];
        } else {
          pairsFile.value = null;
          validationError.value = "File must be a .txt file.";
          return;
        }
    }
  }
}

async function uploadFile() {
  if (!textFile.value || !pairsFile.value) {
    return;
  }

  isUploading.value = true;
  if (fileUrl.value !== null) {
    URL.revokeObjectURL(fileUrl.value);
    fileUrl.value = null;
  }
  resultingFile.value = null;

  const formData = new FormData();
  formData.append("text", textFile.value);
  formData.append("pairs", pairsFile.value);

  try {
    const response = await fetch(
        'http://localhost:8080/api',
        {
          method: "POST",
          body: formData
        }
    );

    if (response.ok) {
      resultingFile.value = await response.blob();
      fileUrl.value = URL.createObjectURL(resultingFile.value);
    } else {
      console.error(response.status + ":" + response.statusText);
    }
  } catch (exception) {
    console.error(exception);
  } finally {
    isUploading.value = false;
  }
}

function clearInput() {
  textFile.value = null;
  pairsFile.value = null;
  resultingFile.value = null;
  if (fileUrl.value !== null) {
    URL.revokeObjectURL(fileUrl.value);
  }
  fileUrl.value = null;
}
</script>


<template>
  <main class="min-h-screen bg-slate-950 text-white flex flex-col items-center px-6 py-12">

    <header class="w-full max-w-3xl flex items-center justify-center gap-3 mb-10">
      <span class="text-violet-400 uppercase font-bold tracking-tight">
        Text Processing Tool
      </span>
    </header>

    <section class="text-center max-w-2xl mb-12">
      <h1 class="text-4xl sm:text-5xl font-bold tracking-tight mb-5">
        Transform your text
      </h1>

      <p class="text-slate-400 text-lg">
        Upload your document and replacement list.
      </p>
    </section>

    <section class="w-full max-w-xl bg-slate-900 border border-slate-800
                    rounded-2xl p-8 shadow-2xl shadow-black/30">


      <div class="text-center">
        <h2 class="text-xl font-semibold mb-2">
          Upload your files
        </h2>

        <p class="text-slate-400 text-sm mb-6">
          Select two .txt files to get started.
        </p>
      </div>


      <div class="border-2 border-dashed border-violet-500/50
                  hover:border-violet-400 hover:bg-violet-500/5
                  transition-all duration-200 rounded-xl p-8
                  flex flex-col items-center text-center">

        <div class="bg-violet-500/10 p-4 rounded-full mb-4">
          <FileTextIcon class="w-8 h-8 text-violet-400"/>
        </div>

        <p class="font-medium mb-2">
          Choose your files
        </p>
        <p class="text-sm text-slate-400 mb-5">
          Two .txt files required
        </p>

        <div class="flex flex-row items-center justify-center gap-2 w-full">
          <label
              for="textFileInput"
              class="block text-sm text-white
                 py-2 px-4
                 rounded-lg border-0
                 bg-violet-600
                 font-semibold hover:bg-violet-500
                 cursor-pointer"
          >
            {{ textFileName }}
          </label>
          <input
              type="file"
              id="textFileInput"
              accept=".txt,text/plain"
              @change="handleFileChange('text', $event)"
              class="hidden"
          />

          <label
              for="pairsFileInput"
              class="block text-sm text-white
                 py-2 px-4
                 rounded-lg border-0
                 bg-violet-600
                 font-semibold hover:bg-violet-500
                 cursor-pointer"
          >
            {{ pairsFileName }}
          </label>
          <input
              type="file"
              id="pairsFileInput"
              accept=".txt,text/plain"
              @change="handleFileChange('pairs', $event)"
              class="hidden"
          />
        </div>
      </div>

      <p v-if="validationError"
         class="text-red-400 text-sm mt-3">
        {{ validationError }}
      </p>

      <button
          v-if="!resultingFile"
          :disabled="!canUpload"
          @click="uploadFile"
          class="w-full mt-6 bg-violet-600 hover:bg-violet-500
               disabled:bg-slate-700 disabled:text-slate-500
               disabled:cursor-not-allowed
               transition-colors duration-200
               rounded-xl py-3 font-semibold"
      >
        {{ isUploading ? 'Processing...' : 'Process files' }}
      </button>

      <button
          v-if="canUpload && resultingFile"
          @click="clearInput"
          class="w-full mt-6 bg-violet-600 hover:bg-violet-500
               disabled:bg-slate-700 disabled:text-slate-500
               disabled:cursor-not-allowed
               transition-colors duration-200
               rounded-xl py-3 font-semibold"
      >
        Upload new file
      </button>

      <a
          v-if="canDownloadFile"
          :href="fileUrl"
          download="resulting-file.txt"
          class="mt-4 flex justify-center items-center gap-2
               w-full rounded-xl py-3 bg-emerald-600
               hover:bg-emerald-500 transition-colors font-semibold"
      >
        Download your file
      </a>
    </section>

    <footer class="mt-auto pt-16 text-xs text-slate-600">
      Made by <a href="https://diegopetkov.me" target="_blank">
      Diego Petkov
    </a>
    </footer>
  </main>
</template>
