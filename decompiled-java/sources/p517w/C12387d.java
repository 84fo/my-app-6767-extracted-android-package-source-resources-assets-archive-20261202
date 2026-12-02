package p517w;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import p261l2.C7418b;

/* JADX INFO: renamed from: w.d */
/* JADX INFO: loaded from: classes.dex */
public final class C12387d {

    /* JADX INFO: renamed from: a */
    public final Intent f45548a;

    /* JADX INFO: renamed from: b */
    public final Bundle f45549b;

    /* JADX INFO: renamed from: w.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static ActivityOptions m47808a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: renamed from: w.d$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static String m47809a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: w.d$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static void m47810a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setShareIdentityEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: w.d$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static void m47811a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setAllowPassThroughOnTouchOutside(z10);
        }
    }

    public C12387d(Intent intent, Bundle bundle) {
        this.f45548a = intent;
        this.f45549b = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m47806a(Intent intent) {
        return !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false);
    }

    /* JADX INFO: renamed from: b */
    public void m47807b(Context context, Uri uri) {
        this.f45548a.setData(uri);
        C7418b.m30996p(context, this.f45548a, this.f45549b);
    }

    /* JADX INFO: renamed from: w.d$e */
    public static final class e {

        /* JADX INFO: renamed from: c */
        public ArrayList<Bundle> f45552c;

        /* JADX INFO: renamed from: d */
        public ActivityOptions f45553d;

        /* JADX INFO: renamed from: e */
        public ArrayList<Bundle> f45554e;

        /* JADX INFO: renamed from: f */
        public SparseArray<Bundle> f45555f;

        /* JADX INFO: renamed from: g */
        public Bundle f45556g;

        /* JADX INFO: renamed from: j */
        public boolean f45559j;

        /* JADX INFO: renamed from: k */
        public ArrayList<Bundle> f45560k;

        /* JADX INFO: renamed from: a */
        public final Intent f45550a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b */
        public final C12384a.a f45551b = new C12384a.a();

        /* JADX INFO: renamed from: h */
        public int f45557h = 0;

        /* JADX INFO: renamed from: i */
        public boolean f45558i = true;

        public e() {
        }

        /* JADX INFO: renamed from: a */
        public C12387d m47812a() {
            if (!this.f45550a.hasExtra("android.support.customtabs.extra.SESSION")) {
                m47819h(null, null);
            }
            ArrayList<Bundle> arrayList = this.f45552c;
            if (arrayList != null) {
                this.f45550a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f45554e;
            if (arrayList2 != null) {
                this.f45550a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f45550a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f45558i);
            this.f45550a.putExtras(this.f45551b.m47796a().m47795a());
            Bundle bundle = this.f45556g;
            if (bundle != null) {
                this.f45550a.putExtras(bundle);
            }
            if (this.f45555f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f45555f);
                this.f45550a.putExtras(bundle2);
            }
            this.f45550a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f45557h);
            ArrayList<Bundle> arrayList3 = this.f45560k;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                this.f45550a.putParcelableArrayListExtra("androidx.browser.customtabs.extra.CUSTOM_CONTENT_ACTIONS", this.f45560k);
            }
            int i10 = Build.VERSION.SDK_INT;
            m47815d();
            if (i10 >= 34) {
                m47820i();
            }
            if (i10 >= 36) {
                m47813b();
            }
            ActivityOptions activityOptions = this.f45553d;
            return new C12387d(this.f45550a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        /* JADX INFO: renamed from: b */
        public final void m47813b() {
            if (this.f45553d == null) {
                this.f45553d = a.m47808a();
            }
            d.m47811a(this.f45553d, C12387d.m47806a(this.f45550a));
        }

        /* JADX INFO: renamed from: c */
        public e m47814c(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the position argument");
            }
            this.f45550a.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final void m47815d() {
            String strM47809a = b.m47809a();
            if (TextUtils.isEmpty(strM47809a)) {
                return;
            }
            Bundle bundleExtra = this.f45550a.hasExtra("com.android.browser.headers") ? this.f45550a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strM47809a);
            this.f45550a.putExtra("com.android.browser.headers", bundleExtra);
        }

        /* JADX INFO: renamed from: e */
        public e m47816e(int i10) {
            return m47817f(i10, 0);
        }

        /* JADX INFO: renamed from: f */
        public e m47817f(int i10, int i11) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
            }
            if (i11 < 0 || i11 > 2) {
                throw new IllegalArgumentException("Invalid value for the activityHeightResizeBehavior argument");
            }
            this.f45550a.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i10);
            this.f45550a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", i11);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public e m47818g(C12389f c12389f) {
            this.f45550a.setPackage(c12389f.m47825e().getPackageName());
            m47819h(c12389f.m47824d(), c12389f.m47826f());
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final void m47819h(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f45550a.putExtras(bundle);
        }

        /* JADX INFO: renamed from: i */
        public final void m47820i() {
            if (this.f45553d == null) {
                this.f45553d = a.m47808a();
            }
            c.m47810a(this.f45553d, this.f45559j);
        }

        public e(C12389f c12389f) {
            if (c12389f != null) {
                m47818g(c12389f);
            }
        }
    }
}
