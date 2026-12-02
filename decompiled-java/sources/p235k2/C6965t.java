package p235k2;

import android.app.RemoteInput;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: k2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C6965t {

    /* JADX INFO: renamed from: a */
    public final String f27558a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f27559b;

    /* JADX INFO: renamed from: c */
    public final CharSequence[] f27560c;

    /* JADX INFO: renamed from: d */
    public final boolean f27561d;

    /* JADX INFO: renamed from: e */
    public final int f27562e;

    /* JADX INFO: renamed from: f */
    public final Bundle f27563f;

    /* JADX INFO: renamed from: g */
    public final Set<String> f27564g;

    /* JADX INFO: renamed from: k2.t$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static RemoteInput m29373a(C6965t c6965t) {
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(c6965t.m29371i()).setLabel(c6965t.m29370h()).setChoices(c6965t.m29367e()).setAllowFreeFormInput(c6965t.m29365c()).addExtras(c6965t.m29369g());
            Set<String> setM29366d = c6965t.m29366d();
            if (setM29366d != null) {
                Iterator<String> it = setM29366d.iterator();
                while (it.hasNext()) {
                    b.m29375a(builderAddExtras, it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c.m29376a(builderAddExtras, c6965t.m29368f());
            }
            return builderAddExtras.build();
        }

        /* JADX INFO: renamed from: b */
        public static Bundle m29374b(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    /* JADX INFO: renamed from: k2.t$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static RemoteInput.Builder m29375a(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    /* JADX INFO: renamed from: k2.t$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static RemoteInput.Builder m29376a(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    /* JADX INFO: renamed from: k2.t$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f27565a;

        /* JADX INFO: renamed from: d */
        public CharSequence f27568d;

        /* JADX INFO: renamed from: e */
        public CharSequence[] f27569e;

        /* JADX INFO: renamed from: b */
        public final Set<String> f27566b = new HashSet();

        /* JADX INFO: renamed from: c */
        public final Bundle f27567c = new Bundle();

        /* JADX INFO: renamed from: f */
        public boolean f27570f = true;

        /* JADX INFO: renamed from: g */
        public int f27571g = 0;

        public d(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.f27565a = str;
        }

        /* JADX INFO: renamed from: a */
        public C6965t m29377a() {
            return new C6965t(this.f27565a, this.f27568d, this.f27569e, this.f27570f, this.f27571g, this.f27567c, this.f27566b);
        }

        /* JADX INFO: renamed from: b */
        public d m29378b(CharSequence charSequence) {
            this.f27568d = charSequence;
            return this;
        }
    }

    public C6965t(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z10, int i10, Bundle bundle, Set<String> set) {
        this.f27558a = str;
        this.f27559b = charSequence;
        this.f27560c = charSequenceArr;
        this.f27561d = z10;
        this.f27562e = i10;
        this.f27563f = bundle;
        this.f27564g = set;
        if (m29368f() == 2 && !m29365c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    /* JADX INFO: renamed from: a */
    public static RemoteInput m29362a(C6965t c6965t) {
        return a.m29373a(c6965t);
    }

    /* JADX INFO: renamed from: b */
    public static RemoteInput[] m29363b(C6965t[] c6965tArr) {
        if (c6965tArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[c6965tArr.length];
        for (int i10 = 0; i10 < c6965tArr.length; i10++) {
            remoteInputArr[i10] = m29362a(c6965tArr[i10]);
        }
        return remoteInputArr;
    }

    /* JADX INFO: renamed from: j */
    public static Bundle m29364j(Intent intent) {
        return a.m29374b(intent);
    }

    /* JADX INFO: renamed from: c */
    public boolean m29365c() {
        return this.f27561d;
    }

    /* JADX INFO: renamed from: d */
    public Set<String> m29366d() {
        return this.f27564g;
    }

    /* JADX INFO: renamed from: e */
    public CharSequence[] m29367e() {
        return this.f27560c;
    }

    /* JADX INFO: renamed from: f */
    public int m29368f() {
        return this.f27562e;
    }

    /* JADX INFO: renamed from: g */
    public Bundle m29369g() {
        return this.f27563f;
    }

    /* JADX INFO: renamed from: h */
    public CharSequence m29370h() {
        return this.f27559b;
    }

    /* JADX INFO: renamed from: i */
    public String m29371i() {
        return this.f27558a;
    }

    /* JADX INFO: renamed from: k */
    public boolean m29372k() {
        if (m29365c()) {
            return false;
        }
        return ((m29367e() != null && m29367e().length != 0) || m29366d() == null || m29366d().isEmpty()) ? false : true;
    }
}
