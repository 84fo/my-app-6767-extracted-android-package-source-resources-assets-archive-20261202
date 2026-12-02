package p331ob;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C1960h2;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.c9 */
/* JADX INFO: loaded from: classes.dex */
public final class C9247c9 {

    /* JADX INFO: renamed from: a */
    public final Context f35090a;

    /* JADX INFO: renamed from: b */
    public Boolean f35091b;

    /* JADX INFO: renamed from: c */
    public long f35092c;

    /* JADX INFO: renamed from: d */
    public C1960h2 f35093d;

    /* JADX INFO: renamed from: e */
    public boolean f35094e;

    /* JADX INFO: renamed from: f */
    public final Long f35095f;

    /* JADX INFO: renamed from: g */
    public String f35096g;

    public C9247c9(Context context, C1960h2 c1960h2, Long l10) {
        this.f35094e = true;
        C9177s.m37507l(context);
        Context applicationContext = context.getApplicationContext();
        C9177s.m37507l(applicationContext);
        this.f35090a = applicationContext;
        this.f35095f = l10;
        if (c1960h2 != null) {
            this.f35093d = c1960h2;
            this.f35094e = c1960h2.f8483h;
            this.f35092c = c1960h2.f8482g;
            this.f35096g = c1960h2.f8485j;
            Bundle bundle = c1960h2.f8484i;
            if (bundle != null) {
                this.f35091b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
