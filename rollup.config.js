const { nodeResolve } = require('@rollup/plugin-node-resolve');
const terser = require('@rollup/plugin-terser');

const banner = `/*! Capacitor Document Scanner Plugin - v3.0.0 */`;

module.exports = {
  input: 'dist/esm/index.js',
  output: [
    {
      file: 'dist/plugin.js',
      format: 'iife',
      name: 'capacitorDocumentScanner',
      globals: {
        '@capacitor/core': 'capacitorExports',
      },
      banner,
      sourcemap: true,
      inlineDynamicImports: true,
    },
    {
      file: 'dist/plugin.cjs.js',
      format: 'cjs',
      banner,
      sourcemap: true,
      inlineDynamicImports: true,
    },
  ],
  external: ['@capacitor/core'],
  plugins: [
    nodeResolve({
      browser: true,
    }),
    terser(),
  ],
};
