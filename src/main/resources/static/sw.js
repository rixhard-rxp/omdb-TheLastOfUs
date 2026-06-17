const CACHE_NAME = 'omdb-pwa-v1';
const ASSETS = [
  '/',
  '/styles.css',
  'https://cdn-icons-png.flaticon.com/512/3658/3658959.png'
];

// Instala el Service Worker y guardar en caché el diseño basee
self.addEventListener('install', (e) => {
  e.waitUntil(
    caches.open(CACHE_NAME).then((cache) => {
      return cache.addAll(ASSETS);
    })
  );
});

// Activa y limpia caché antigua
self.addEventListener('activate', (e) => {
  e.waitUntil(
    caches.keys().then((keys) => {
      return Promise.all(
        keys.map((key) => {
          if (key !== CACHE_NAME) {
            return caches.delete(key);
          }
        })
      );
    })
  );
});

self.addEventListener('fetch', (e) => {
  const url = new URL(e.request.url);

  // SI ES UN ARCHIVO ESTÁTICO (CSS o Imágenes), se busca en caché para soporte offline
  if (url.pathname.endsWith('.css') || url.pathname.includes('flaticon.com')) {
    e.respondWith(
      caches.match(e.request).then((cachedResponse) => {
        return cachedResponse || fetch(e.request);
      })
    );
  } else {
    // PARA TODO LO DEMÁS (Filtros, páginas, controladores de Java), vamos directo a Internet
    e.respondWith(
      fetch(e.request).catch(() => {
        // Solo si se cae el internet por completo, intentamos responder con la raíz del caché
        return caches.match('/', { ignoreSearch: true });
      })
    );
  }
});