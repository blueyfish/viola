// SPDX-FileCopyrightText: Tipz Team
// SPDX-License-Identifier: Apache-2.0

package tipz.viola.settings.migrations

import android.view.View.LAYER_TYPE_HARDWARE
import tipz.viola.settings.DeprecatedSettingKey
import tipz.viola.settings.SettingsKeys
import tipz.viola.settings.SettingsSharedPreference

@OptIn(DeprecatedSettingKey::class)
object FrancescoMigrations : Migration(5) {
    override val keyPairsUpdate: Array<Pair<String, Any>> =
        arrayOf(
            Pair(SettingsKeys.startPageColor, -1),
            Pair(SettingsKeys.autoFadeToolbar, 1),
            Pair(SettingsKeys.legacyToolbar, 0),
            Pair(SettingsKeys.historySearchSuggestions, 1),
            Pair(SettingsKeys.renderingLayers, LAYER_TYPE_HARDWARE),
            Pair(SettingsKeys.sendReferer, 1),
        )
    override val keysRemoval: Array<String> =
        arrayOf(
            SettingsKeys.adServerId,
            SettingsKeys.adServerUrl,
        )

    override fun process(pref: SettingsSharedPreference) {}
}
