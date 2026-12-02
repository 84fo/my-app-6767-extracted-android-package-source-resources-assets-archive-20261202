package p102ed;

import android.content.ContentResolver;
import android.provider.Settings;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: ed.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4180a {
    /* JADX INFO: renamed from: a */
    public float m20577a(@NonNull ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
    }
}
