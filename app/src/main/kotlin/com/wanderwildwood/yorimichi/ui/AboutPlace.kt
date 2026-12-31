package com.wanderwildwood.yorimichi.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mudita.mmd.components.text.TextMMD
import com.wanderwildwood.yorimichi.R
import com.wanderwildwood.yorimichi.core.Attractor
import com.wanderwildwood.yorimichi.walk.Leg
import com.wanderwildwood.yorimichi.walk.bearing
import com.wanderwildwood.yorimichi.walk.coordinate
import com.wanderwildwood.yorimichi.walk.reading

/** The quiet line that opens [AboutPlaceDialog]. */
@Composable
fun AboutPlaceLine(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .heightIn(min = 48.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TextMMD(
            text = stringResource(R.string.walk_about_place),
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f, fill = false),
        )
        Spacer(Modifier.width(8.dp))
        // A mark for the eye; a screen reader already says it is a button.
        TextMMD(
            text = "\u203A",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.clearAndSetSemantics {},
        )
    }
}

/** The coordinate, the bearing in degrees (not once arrived) and how the points fell here. */
@Composable
fun AboutPlaceDialog(attractor: Attractor, leg: Leg, onDismiss: () -> Unit) {
    EInkDialog(onDismiss = onDismiss) {
        Column(
            modifier = Modifier.weight(1f, fill = false).fillMaxWidth().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            TextMMD(
                text = stringResource(R.string.walk_about_place),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.semantics { heading() },
            )
            TextMMD(text = coordinate(attractor.point), style = MaterialTheme.typography.bodyMedium)
            if (!leg.arrived) {
                TextMMD(text = said(bearing(leg.bearingDegrees)), style = MaterialTheme.typography.bodyMedium)
            }
            TextMMD(text = said(reading(attractor.concentration)), style = MaterialTheme.typography.bodyMedium)
        }
        Spacer(Modifier.height(18.dp))
        HouseButton(stringResource(R.string.settings_cd_close), onDismiss, Modifier.fillMaxWidth())
    }
}
