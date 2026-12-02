package com.roblox.client.flags;

import androidx.annotation.NonNull;
import bi.C1334f;
import com.github.luben.zstd.BuildConfig;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import p340ok.C9721q;

/* JADX INFO: renamed from: com.roblox.client.flags.a */
/* JADX INFO: loaded from: classes2.dex */
public class C2962a<T> {

    /* JADX INFO: renamed from: a */
    public int f11688a;

    /* JADX INFO: renamed from: b */
    public T[] f11689b;

    /* JADX INFO: renamed from: c */
    public Optional<String> f11690c;

    /* JADX INFO: renamed from: com.roblox.client.flags.a$a */
    public static class a extends C2962a<Boolean> {
        public a(String str, Boolean bool, boolean z10) {
            super(str, bool, z10);
        }

        /* JADX INFO: renamed from: k */
        public Boolean m15479k() {
            return m15469a() ? Boolean.valueOf(C1334f.f5715a.m7056l(mo15470b(), m15472d().booleanValue())) : (Boolean) super.mo15477i();
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.a$b */
    public static class b extends C2962a<Integer> {
        public b(String str, Integer num, boolean z10) {
            super(str, num, z10);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.a$c */
    public static class c extends C2962a<Long> {
        public c(String str, Long l10, boolean z10) {
            super(str, l10, z10);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.a$d */
    public static class d extends e<Boolean> {
        public d(String str, Boolean bool, boolean z10) {
            super(str, bool, z10);
        }

        @Override // com.roblox.client.flags.C2962a
        @NonNull
        /* JADX INFO: renamed from: b */
        public String mo15470b() {
            String strMo15470b = super.mo15470b();
            if (strMo15470b.isEmpty()) {
                return BuildConfig.FLAVOR;
            }
            return "FFlag" + strMo15470b;
        }

        @Override // com.roblox.client.flags.C2962a.e
        /* JADX INFO: renamed from: m */
        public void mo15481m(String str, int i10) {
            FlagJniInterface.nativeRegisterFFlag(str, i10);
        }

        @Override // com.roblox.client.flags.C2962a.e
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Boolean mo15480k(String str, Boolean bool) {
            return Boolean.valueOf(FlagJniInterface.nativeGetFFlag(str, bool.booleanValue()));
        }

        /* JADX INFO: renamed from: o */
        public Boolean m15483o() {
            if (!m15469a()) {
                return (Boolean) super.mo15477i();
            }
            if (m15484l()) {
                C2963b.f11693a.m15495h(this.f11691d);
            }
            return Boolean.valueOf(C1334f.f5715a.m7059o(mo15470b(), m15472d().booleanValue()));
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.a$e */
    public static abstract class e<T> extends C2962a<T> {

        /* JADX INFO: renamed from: d */
        public final String f11691d;

        /* JADX INFO: renamed from: e */
        public final AtomicBoolean f11692e;

        public e(String str, T t8, boolean z10) {
            super(str, t8, z10);
            this.f11692e = new AtomicBoolean(true);
            this.f11691d = str;
        }

        @Override // com.roblox.client.flags.C2962a
        /* JADX INFO: renamed from: i */
        public T mo15477i() {
            C2963b c2963b = C2963b.f11693a;
            if (c2963b.m15494g()) {
                if (m15484l()) {
                    mo15481m(this.f11691d, c2963b.m15492e());
                }
                return mo15480k(this.f11691d, m15472d());
            }
            C9721q.m38951k("Roblox.AppFlag", "Native flag '" + this.f11691d + "' accessed before native flags are initialized. Returning initial value.");
            return m15472d();
        }

        /* JADX INFO: renamed from: k */
        public abstract T mo15480k(String str, T t8);

        /* JADX INFO: renamed from: l */
        public boolean m15484l() {
            return this.f11692e.getAndSet(false);
        }

        /* JADX INFO: renamed from: m */
        public abstract void mo15481m(String str, int i10);
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.a$f */
    public static class f extends e<Integer> {
        public f(String str, Integer num, boolean z10) {
            super(str, num, z10);
        }

        @Override // com.roblox.client.flags.C2962a.e
        /* JADX INFO: renamed from: m */
        public void mo15481m(String str, int i10) {
            FlagJniInterface.nativeRegisterFInt(str, i10);
        }

        @Override // com.roblox.client.flags.C2962a.e
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Integer mo15480k(String str, Integer num) {
            return Integer.valueOf(FlagJniInterface.nativeGetFInt(str, num.intValue()));
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.a$g */
    public static class g extends e<String> {
        public g(String str, String str2, boolean z10) {
            super(str, str2, z10);
        }

        @Override // com.roblox.client.flags.C2962a.e
        /* JADX INFO: renamed from: m */
        public void mo15481m(String str, int i10) {
            FlagJniInterface.nativeRegisterFString(str, i10);
        }

        @Override // com.roblox.client.flags.C2962a.e
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public String mo15480k(String str, String str2) {
            return FlagJniInterface.nativeGetFString(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.a$h */
    public static class h {
        /* JADX INFO: renamed from: a */
        public static int m15487a() {
            return 4;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.a$i */
    public static class i extends C2962a<String> {
        public i(String str, String str2, boolean z10) {
            super(str, str2, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m15469a() {
        return this.f11690c.isPresent();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public String mo15470b() {
        return this.f11690c.orElse(BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: c */
    public void m15471c(int i10) {
        m15474f(null, i10);
    }

    /* JADX INFO: renamed from: d */
    public T m15472d() {
        return m15478j(0);
    }

    /* JADX INFO: renamed from: e */
    public int m15473e() {
        return this.f11688a;
    }

    /* JADX INFO: renamed from: f */
    public void m15474f(T t8, int i10) {
        if (i10 == 0) {
            return;
        }
        this.f11689b[i10] = t8;
        int i11 = this.f11688a;
        if (i10 >= i11) {
            if (t8 == null) {
                m15476h(i11);
            } else {
                this.f11688a = i10;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m15475g(T t8) {
        this.f11689b[0] = t8;
    }

    /* JADX INFO: renamed from: h */
    public final void m15476h(int i10) {
        while (i10 >= 0) {
            if (this.f11689b[i10] != null) {
                this.f11688a = i10;
                return;
            }
            i10--;
        }
    }

    /* JADX INFO: renamed from: i */
    public T mo15477i() {
        return this.f11689b[this.f11688a];
    }

    /* JADX INFO: renamed from: j */
    public T m15478j(int i10) {
        return this.f11689b[i10];
    }

    public C2962a(String str, T t8, boolean z10) {
        T[] tArr = (T[]) new Object[h.m15487a()];
        this.f11689b = tArr;
        tArr[0] = t8;
        this.f11688a = 0;
        if (z10) {
            this.f11690c = Optional.of(str);
        } else {
            this.f11690c = Optional.empty();
        }
    }
}
