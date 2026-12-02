package p492v;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.SparseArray;

/* JADX INFO: renamed from: v.b */
/* JADX INFO: loaded from: classes.dex */
public class C11951b {

    /* JADX INFO: renamed from: a */
    public final Intent f43871a;

    /* JADX INFO: renamed from: v.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Intent f43872a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b */
        public final C11950a.b f43873b = new C11950a.b();

        /* JADX INFO: renamed from: c */
        public SparseArray<Bundle> f43874c;

        /* JADX INFO: renamed from: d */
        public Bundle f43875d;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public C11951b m46353a() {
            this.f43872a.putExtra("androidx.browser.auth.extra.LAUNCH_AUTH_TAB", true);
            C11952c c11952c = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!this.f43872a.hasExtra("android.support.customtabs.extra.SESSION")) {
                m46354b(null, null);
            }
            this.f43872a.putExtras(this.f43873b.m46352a().m46351a());
            Bundle bundle = this.f43875d;
            if (bundle != null) {
                this.f43872a.putExtras(bundle);
            }
            if (this.f43874c != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f43874c);
                this.f43872a.putExtras(bundle2);
            }
            return new C11951b(this.f43872a, c11952c, objArr2 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m46354b(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f43872a.putExtras(bundle);
        }
    }

    public C11951b(Intent intent, C11952c c11952c, C11952c.a aVar) {
        this.f43871a = intent;
    }
}
