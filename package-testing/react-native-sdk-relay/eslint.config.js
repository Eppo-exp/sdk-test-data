// https://docs.expo.dev/guides/using-eslint/
const { defineConfig } = require('eslint/config');
const expoConfig = require('eslint-config-expo/flat');
const prettierRecommended = require('eslint-plugin-prettier/recommended');

module.exports = defineConfig([
  { ignores: ['dist/*', '.expo/*'] },
  expoConfig,
  prettierRecommended,
  {
    rules: {
      // These rules became errors in eslint-config-expo 58. The existing screens do not follow them yet.
      'react-hooks/set-state-in-effect': 'warn',
      'react/no-unescaped-entities': 'warn',
    },
  },
]);
