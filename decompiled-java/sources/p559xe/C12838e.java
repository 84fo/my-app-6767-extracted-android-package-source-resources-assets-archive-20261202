package p559xe;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import cf.C1588a0;
import cf.C1610j0;
import java.io.IOException;
import p131ff.C5204p;
import re.InterfaceC10704s;

/* JADX INFO: renamed from: xe.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12838e implements InterfaceC10704s {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences.Editor f47087a;

    /* JADX INFO: renamed from: b */
    public final String f47088b;

    public C12838e(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f47088b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f47087a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f47087a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // re.InterfaceC10704s
    /* JADX INFO: renamed from: a */
    public void mo42096a(C1610j0 c1610j0) throws IOException {
        if (!this.f47087a.putString(this.f47088b, C5204p.m24196b(c1610j0.m13732n())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // re.InterfaceC10704s
    /* JADX INFO: renamed from: b */
    public void mo42097b(C1588a0 c1588a0) throws IOException {
        if (!this.f47087a.putString(this.f47088b, C5204p.m24196b(c1588a0.m13732n())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
