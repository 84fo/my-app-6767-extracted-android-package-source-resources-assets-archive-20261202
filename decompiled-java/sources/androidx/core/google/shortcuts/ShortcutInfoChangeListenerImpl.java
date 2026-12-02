package androidx.core.google.shortcuts;

import android.content.Context;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.IconCompat;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p284m2.AbstractC7865b;
import p284m2.C7866c;
import p322o2.C9083a;
import p322o2.C9084b;
import p322o2.C9085c;
import p355p2.C9887a;
import p525w8.AbstractC12511b;
import p525w8.AbstractC12517h;
import p525w8.InterfaceC12510a;
import p525w8.InterfaceC12516g;
import re.C10701p;

/* JADX INFO: loaded from: classes.dex */
public class ShortcutInfoChangeListenerImpl extends AbstractC7865b {

    /* JADX INFO: renamed from: a */
    public final Context f1969a;

    /* JADX INFO: renamed from: b */
    public final AbstractC12511b f1970b;

    /* JADX INFO: renamed from: c */
    public final AbstractC12517h f1971c;

    /* JADX INFO: renamed from: d */
    public final C10701p f1972d;

    /* JADX INFO: renamed from: androidx.core.google.shortcuts.ShortcutInfoChangeListenerImpl$a */
    public static class C0336a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public static C9083a m1906a(@NonNull String str, PersistableBundle persistableBundle) {
            String[] stringArray;
            C9083a c9083aM49081g = new C9083a().m49081g(str);
            if (persistableBundle != null && (stringArray = persistableBundle.getStringArray(str)) != null) {
                ArrayList arrayList = new ArrayList();
                for (String str2 : stringArray) {
                    C9084b c9084bM49081g = new C9084b().m49081g(str2);
                    String[] stringArray2 = persistableBundle.getStringArray(str + "/" + str2);
                    if (stringArray2 != null && stringArray2.length != 0) {
                        c9084bM49081g.m37131l(stringArray2);
                        arrayList.add(c9084bM49081g);
                    }
                }
                if (arrayList.size() > 0) {
                    c9083aM49081g.m37130l((C9084b[]) arrayList.toArray(new C9084b[0]));
                }
            }
            return c9083aM49081g;
        }
    }

    public ShortcutInfoChangeListenerImpl(Context context, AbstractC12511b abstractC12511b, AbstractC12517h abstractC12517h, C10701p c10701p) {
        this.f1969a = context;
        this.f1970b = abstractC12511b;
        this.f1971c = abstractC12517h;
        this.f1972d = c10701p;
    }

    @NonNull
    public static ShortcutInfoChangeListenerImpl getInstance(@NonNull Context context) {
        return new ShortcutInfoChangeListenerImpl(context, AbstractC12511b.m48078a(context), AbstractC12517h.m48083b(context), C9887a.m39458c(context));
    }

    @Override // p284m2.AbstractC7865b
    /* JADX INFO: renamed from: a */
    public void mo1900a() {
        this.f1970b.mo48080c();
    }

    @Override // p284m2.AbstractC7865b
    /* JADX INFO: renamed from: b */
    public void mo1901b(@NonNull List<C7866c> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<C7866c> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m1905f(it.next()).m49075a());
        }
        this.f1970b.mo48081d((InterfaceC12516g[]) arrayList.toArray(new InterfaceC12516g[0]));
    }

    @Override // p284m2.AbstractC7865b
    /* JADX INFO: renamed from: c */
    public void mo1902c(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C9887a.m39457b(this.f1969a, it.next()));
        }
        this.f1970b.mo48079b((String[]) arrayList.toArray(new String[0]));
    }

    @Override // p284m2.AbstractC7865b
    /* JADX INFO: renamed from: d */
    public void mo1903d(@NonNull List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f1971c.mo48084a(m1904e(C9887a.m39457b(this.f1969a, it.next())));
        }
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public final InterfaceC12510a m1904e(@NonNull String str) {
        return new InterfaceC12510a.a("ViewAction").m48077b(BuildConfig.FLAVOR, str).m48076a();
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public final C9085c m1905f(@NonNull C7866c c7866c) {
        String strM39457b = C9887a.m39457b(this.f1969a, c7866c.m32313f());
        C9085c c9085cM37135o = new C9085c().m49079e(c7866c.m32313f()).m49082h(strM39457b).m37134n(c7866c.m32317m().toString()).m37135o(C9887a.m39456a(this.f1969a, c7866c.m32314g(), this.f1972d));
        if (c7866c.m32315j() != null) {
            c9085cM37135o.m37133m(c7866c.m32315j().toString());
        }
        if (c7866c.m32310c() != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : c7866c.m32310c()) {
                if (C9887a.m39459d(str)) {
                    arrayList.add(C0336a.m1906a(str, c7866c.m32311d()));
                }
            }
            if (!arrayList.isEmpty()) {
                c9085cM37135o.m37132l((C9083a[]) arrayList.toArray(new C9083a[0]));
            }
        }
        if (c7866c.m32312e() != null) {
            IconCompat iconCompatM32312e = c7866c.m32312e();
            if (iconCompatM32312e.m1938i() == 6 || iconCompatM32312e.m1938i() == 4) {
                c9085cM37135o.m49080f(iconCompatM32312e.m1939j().toString());
            }
        }
        return c9085cM37135o;
    }
}
