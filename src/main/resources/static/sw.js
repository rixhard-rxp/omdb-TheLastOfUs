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

// Intercepta las peticiones para permitir funcionamiento offline básico
// Interceptar peticiones para permitir funcionamiento offline con o sin filtros
self.addEventListener('fetch', (e) => {
  e.respondWith(
    // ignoreSearch: true hace que /?tipo=game cargue el '/' que está guardado en caché
    caches.match(e.request, { ignoreSearch: true }).then((cachedResponse) => {
      // Si está en caché lo devuelve, si no, intenta ir a internet
      return cachedResponse || fetch(e.request).catch(() => {
        // Si no hay internet ni caché, responde con un estado vacío controlado
        return null;
      });
    })
  );
});