package com.filestech.appmanager.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.filestech.appmanager.R

/**
 * Brand title for `TopAppBar { title = { … } }`.
 *
 * Two-line layout:
 *   [icon 28 dp]   App Manager Tech       ← R.string.app_name, Bold
 *   <screen name>                         ← passed in via [screenTitle], smaller
 *
 * Used on every screen EXCEPT [com.filestech.appmanager.ui.screens.about.AboutScreen],
 * which keeps a plain title (the About page is itself dedicated to the brand
 * and printing it twice would be redundant).
 *
 * The mark is the app's own icon (the Files Tech checkered mark until 0.5.3), as in SMS Tech and
 * Notes Tech: `res/drawable-nodpi/ic_app_logo.png`, 168 px = 28 dp × 6, the icon set's 1024 px
 * render reduced with Lanczos. Not the splash logo (512 px): Compose shrinks without mipmaps, and a
 * large picture comes out jagged at 28 dp. Small enough to decode (110 KB of RGBA) where the 500 px
 * PNG replaced in v0.1.3 (audit P-1) took about 1 MB.
 */
@Composable
fun BrandedTitle(screenTitle: String) {
    // v0.5.0 — the logo and the app name on one line, as in Notes Tech and Agenda Tech, and the
    // screen's title below both, aligned under the logo. (v0.1.3 stacked the two texts beside it.)
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // 28 dp, as in SMS Tech and Notes Tech: the three tiles and the magnifier need it. No clip,
            // the picture carries its own rounded corners.
            Image(
                painter = painterResource(id = R.drawable.ic_app_logo),
                contentDescription = null,
                modifier = Modifier.size(28.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text       = stringResource(R.string.app_name),
                style      = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines   = 1,
                overflow   = TextOverflow.Ellipsis,
            )
        }
        // v0.1.3 audit M-3 fix — text kept in its natural casing so TalkBack reads it as words, not
        // letter by letter (`uppercase()` made it spell every title on 16 screens).
        Text(
            text       = screenTitle,
            style      = MaterialTheme.typography.bodyMedium.copy(
                letterSpacing = 0.08.sp,
            ),
            fontWeight = FontWeight.SemiBold,
            color      = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines   = 1,
            overflow   = TextOverflow.Ellipsis,
            modifier   = Modifier.padding(top = 6.dp),
        )
    }
}
