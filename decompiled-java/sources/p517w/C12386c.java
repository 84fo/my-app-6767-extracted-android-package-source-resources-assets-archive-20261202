package p517w;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p035c.InterfaceC1428a;
import p035c.InterfaceC1429b;

/* JADX INFO: renamed from: w.c */
/* JADX INFO: loaded from: classes.dex */
public class C12386c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1429b f45509a;

    /* JADX INFO: renamed from: b */
    public final ComponentName f45510b;

    /* JADX INFO: renamed from: c */
    public final Context f45511c;

    /* JADX INFO: renamed from: w.c$a */
    public class a extends InterfaceC1428a.a {

        /* JADX INFO: renamed from: a */
        public Handler f45512a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C12385b f45513b;

        /* JADX INFO: renamed from: w.c$a$a, reason: collision with other inner class name */
        public class RunnableC14268a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Bundle f45515a;

            public RunnableC14268a(Bundle bundle) {
                this.f45515a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.onUnminimized(this.f45515a);
            }
        }

        /* JADX INFO: renamed from: w.c$a$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f45517a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Bundle f45518b;

            public b(int i10, Bundle bundle) {
                this.f45517a = i10;
                this.f45518b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.onNavigationEvent(this.f45517a, this.f45518b);
            }
        }

        /* JADX INFO: renamed from: w.c$a$c */
        public class c implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f45520a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Bundle f45521b;

            public c(String str, Bundle bundle) {
                this.f45520a = str;
                this.f45521b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.extraCallback(this.f45520a, this.f45521b);
            }
        }

        /* JADX INFO: renamed from: w.c$a$d */
        public class d implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Bundle f45523a;

            public d(Bundle bundle) {
                this.f45523a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.onMessageChannelReady(this.f45523a);
            }
        }

        /* JADX INFO: renamed from: w.c$a$e */
        public class e implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f45525a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Bundle f45526b;

            public e(String str, Bundle bundle) {
                this.f45525a = str;
                this.f45526b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.onPostMessage(this.f45525a, this.f45526b);
            }
        }

        /* JADX INFO: renamed from: w.c$a$f */
        public class f implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f45528a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Uri f45529b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ boolean f45530c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Bundle f45531d;

            public f(int i10, Uri uri, boolean z10, Bundle bundle) {
                this.f45528a = i10;
                this.f45529b = uri;
                this.f45530c = z10;
                this.f45531d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.onRelationshipValidationResult(this.f45528a, this.f45529b, this.f45530c, this.f45531d);
            }
        }

        /* JADX INFO: renamed from: w.c$a$g */
        public class g implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f45533a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f45534b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Bundle f45535c;

            public g(int i10, int i11, Bundle bundle) {
                this.f45533a = i10;
                this.f45534b = i11;
                this.f45535c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.onActivityResized(this.f45533a, this.f45534b, this.f45535c);
            }
        }

        /* JADX INFO: renamed from: w.c$a$h */
        public class h implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Bundle f45537a;

            public h(Bundle bundle) {
                this.f45537a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.onWarmupCompleted(this.f45537a);
            }
        }

        /* JADX INFO: renamed from: w.c$a$i */
        public class i implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f45539a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f45540b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ int f45541c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ int f45542d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f45543e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ Bundle f45544f;

            public i(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
                this.f45539a = i10;
                this.f45540b = i11;
                this.f45541c = i12;
                this.f45542d = i13;
                this.f45543e = i14;
                this.f45544f = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.onActivityLayout(this.f45539a, this.f45540b, this.f45541c, this.f45542d, this.f45543e, this.f45544f);
            }
        }

        /* JADX INFO: renamed from: w.c$a$j */
        public class j implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Bundle f45546a;

            public j(Bundle bundle) {
                this.f45546a = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f45513b.onMinimized(this.f45546a);
            }
        }

        public a(C12385b c12385b) {
            this.f45513b = c12385b;
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: A */
        public void mo7680A(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new i(i10, i11, i12, i13, i14, bundle));
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: B1 */
        public void mo7681B1(int i10, int i11, Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new g(i10, i11, bundle));
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: M */
        public Bundle mo7682M(String str, Bundle bundle) {
            C12385b c12385b = this.f45513b;
            if (c12385b == null) {
                return null;
            }
            return c12385b.extraCallbackWithResult(str, bundle);
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: S1 */
        public void mo7683S1(int i10, Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new b(i10, bundle));
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: d2 */
        public void mo7684d2(String str, Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new e(str, bundle));
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: f2 */
        public void mo7685f2(Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new d(bundle));
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: h2 */
        public void mo7686h2(int i10, Uri uri, boolean z10, Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new f(i10, uri, z10, bundle));
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: n0 */
        public void mo7687n0(String str, Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new c(str, bundle));
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: q0 */
        public void mo7688q0(Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new h(bundle));
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: t1 */
        public void mo7689t1(Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new j(bundle));
        }

        @Override // p035c.InterfaceC1428a
        /* JADX INFO: renamed from: w1 */
        public void mo7690w1(Bundle bundle) {
            if (this.f45513b == null) {
                return;
            }
            this.f45512a.post(new RunnableC14268a(bundle));
        }
    }

    public C12386c(InterfaceC1429b interfaceC1429b, ComponentName componentName, Context context) {
        this.f45509a = interfaceC1429b;
        this.f45510b = componentName;
        this.f45511c = context;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m47797a(Context context, String str, AbstractServiceConnectionC12388e abstractServiceConnectionC12388e) {
        abstractServiceConnectionC12388e.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Service Intents must be explicit");
        }
        intent.setPackage(str);
        return context.bindService(intent, abstractServiceConnectionC12388e, 33);
    }

    /* JADX INFO: renamed from: c */
    public static String m47798c(Context context, List<String> list) {
        return m47799d(context, list, false);
    }

    /* JADX INFO: renamed from: d */
    public static String m47799d(Context context, List<String> list, boolean z10) {
        ResolveInfo resolveInfoResolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList<>() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z10 && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m47800e(Context context, String str) {
        return m47801h(context, str, "androidx.browser.auth.category.AuthTab");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m47801h(Context context, String str, String str2) {
        IntentFilter intentFilter;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 64)) {
            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
            if (serviceInfo != null && str.equals(serviceInfo.packageName) && (intentFilter = resolveInfo.filter) != null && intentFilter.hasCategory(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1428a.a m47802b(C12385b c12385b) {
        return new a(c12385b);
    }

    /* JADX INFO: renamed from: f */
    public C12389f m47803f(C12385b c12385b) {
        return m47804g(c12385b, null);
    }

    /* JADX INFO: renamed from: g */
    public final C12389f m47804g(C12385b c12385b, PendingIntent pendingIntent) {
        boolean zMo7696K;
        InterfaceC1428a.a aVarM47802b = m47802b(c12385b);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                zMo7696K = this.f45509a.mo7697m(aVarM47802b, bundle);
            } else {
                zMo7696K = this.f45509a.mo7696K(aVarM47802b);
            }
            if (zMo7696K) {
                return new C12389f(this.f45509a, aVarM47802b, this.f45510b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m47805i(long j10) {
        try {
            return this.f45509a.mo7699p1(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
