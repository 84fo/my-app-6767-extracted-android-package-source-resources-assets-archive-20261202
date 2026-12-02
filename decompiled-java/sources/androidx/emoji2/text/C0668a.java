package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p495v2.C11969e;
import p549x2.C12778g;

/* JADX INFO: renamed from: androidx.emoji2.text.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0668a {

    /* JADX INFO: renamed from: androidx.emoji2.text.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final b f2856a;

        public a(b bVar) {
            this.f2856a = bVar == null ? m3495e() : bVar;
        }

        @NonNull
        /* JADX INFO: renamed from: e */
        public static b m3495e() {
            return Build.VERSION.SDK_INT >= 28 ? new d() : new c();
        }

        /* JADX INFO: renamed from: a */
        public final C0670c.c m3496a(@NonNull Context context, C11969e c11969e) {
            if (c11969e == null) {
                return null;
            }
            return new C0672e(context, c11969e);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public final List<List<byte[]>> m3497b(@NonNull Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        /* JADX INFO: renamed from: c */
        public C0670c.c m3498c(@NonNull Context context) {
            return m3496a(context, m3502h(context));
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public final C11969e m3499d(@NonNull ProviderInfo providerInfo, @NonNull PackageManager packageManager) {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new C11969e(str, str2, "emojicompat-emoji-font", m3497b(this.f2856a.mo3504b(packageManager, str2)));
        }

        /* JADX INFO: renamed from: f */
        public final boolean m3500f(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        /* JADX INFO: renamed from: g */
        public final ProviderInfo m3501g(@NonNull PackageManager packageManager) {
            Iterator<ResolveInfo> it = this.f2856a.mo3505c(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfoMo3503a = this.f2856a.mo3503a(it.next());
                if (m3500f(providerInfoMo3503a)) {
                    return providerInfoMo3503a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: h */
        public C11969e m3502h(@NonNull Context context) {
            PackageManager packageManager = context.getPackageManager();
            C12778g.m48588h(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoM3501g = m3501g(packageManager);
            if (providerInfoM3501g == null) {
                return null;
            }
            try {
                return m3499d(providerInfoM3501g, packageManager);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.a$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public ProviderInfo mo3503a(@NonNull ResolveInfo resolveInfo) {
            throw null;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public Signature[] mo3504b(@NonNull PackageManager packageManager, @NonNull String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public List<ResolveInfo> mo3505c(@NonNull PackageManager packageManager, @NonNull Intent intent, int i10) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.a$c */
    public static class c extends b {
        @Override // androidx.emoji2.text.C0668a.b
        /* JADX INFO: renamed from: a */
        public ProviderInfo mo3503a(@NonNull ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.C0668a.b
        @NonNull
        /* JADX INFO: renamed from: c */
        public List<ResolveInfo> mo3505c(@NonNull PackageManager packageManager, @NonNull Intent intent, int i10) {
            return packageManager.queryIntentContentProviders(intent, i10);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.a$d */
    public static class d extends c {
        @Override // androidx.emoji2.text.C0668a.b
        @NonNull
        /* JADX INFO: renamed from: b */
        public Signature[] mo3504b(@NonNull PackageManager packageManager, @NonNull String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0672e m3494a(@NonNull Context context) {
        return (C0672e) new a(null).m3498c(context);
    }
}
