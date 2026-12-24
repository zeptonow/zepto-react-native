/*
 * Copyright (c) Meta Platforms, Inc. and affiliates.
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.facebook.react.internal.featureflags

public class ReactNativeFeatureFlagsOverrides_RNOSS_Stable_Android() :
    ReactNativeNewArchitectureFeatureFlagsDefaults() {
  // zepto: stay on the Kotlin NativeAnimated engine, as on 0.85.3. Our never-throw guards live
  // there, and the C++ engine is a separate rollout. The shared backend needs the C++ engine.
  override fun cxxNativeAnimatedEnabled(): Boolean = false

  override fun enableImmediateUpdateModeForScrollContentView(): Boolean = true

  override fun optimizedAnimatedPropUpdates(): Boolean = false

  override fun useSharedAnimatedBackend(): Boolean = false
}
