package p520w2;

import java.util.Locale;

/* JADX INFO: renamed from: w2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C12414g {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC12413f f45657a = new e(null, false);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC12413f f45658b = new e(null, true);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC12413f f45659c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC12413f f45660d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC12413f f45661e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC12413f f45662f;

    /* JADX INFO: renamed from: w2.g$a */
    public static class a implements c {

        /* JADX INFO: renamed from: b */
        public static final a f45663b = new a(true);

        /* JADX INFO: renamed from: a */
        public final boolean f45664a;

        public a(boolean z10) {
            this.f45664a = z10;
        }

        @Override // p520w2.C12414g.c
        /* JADX INFO: renamed from: a */
        public int mo47961a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iM47959a = C12414g.m47959a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iM47959a != 0) {
                    if (iM47959a != 1) {
                        continue;
                    } else if (!this.f45664a) {
                        return 1;
                    }
                    i10++;
                    z10 = z10;
                } else if (this.f45664a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f45664a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: renamed from: w2.g$b */
    public static class b implements c {

        /* JADX INFO: renamed from: a */
        public static final b f45665a = new b();

        @Override // p520w2.C12414g.c
        /* JADX INFO: renamed from: a */
        public int mo47961a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iM47960b = 2;
            while (i10 < i12 && iM47960b == 2) {
                iM47960b = C12414g.m47960b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iM47960b;
        }
    }

    /* JADX INFO: renamed from: w2.g$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        int mo47961a(CharSequence charSequence, int i10, int i11);
    }

    /* JADX INFO: renamed from: w2.g$d */
    public static abstract class d implements InterfaceC12413f {

        /* JADX INFO: renamed from: a */
        public final c f45666a;

        public d(c cVar) {
            this.f45666a = cVar;
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo47962a();

        /* JADX INFO: renamed from: b */
        public final boolean m47963b(CharSequence charSequence, int i10, int i11) {
            int iMo47961a = this.f45666a.mo47961a(charSequence, i10, i11);
            if (iMo47961a == 0) {
                return true;
            }
            if (iMo47961a != 1) {
                return mo47962a();
            }
            return false;
        }

        @Override // p520w2.InterfaceC12413f
        public boolean isRtl(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f45666a == null ? mo47962a() : m47963b(charSequence, i10, i11);
        }
    }

    /* JADX INFO: renamed from: w2.g$e */
    public static class e extends d {

        /* JADX INFO: renamed from: b */
        public final boolean f45667b;

        public e(c cVar, boolean z10) {
            super(cVar);
            this.f45667b = z10;
        }

        @Override // p520w2.C12414g.d
        /* JADX INFO: renamed from: a */
        public boolean mo47962a() {
            return this.f45667b;
        }
    }

    /* JADX INFO: renamed from: w2.g$f */
    public static class f extends d {

        /* JADX INFO: renamed from: b */
        public static final f f45668b = new f();

        public f() {
            super(null);
        }

        @Override // p520w2.C12414g.d
        /* JADX INFO: renamed from: a */
        public boolean mo47962a() {
            return C12415h.m47964a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f45665a;
        f45659c = new e(bVar, false);
        f45660d = new e(bVar, true);
        f45661e = new e(a.f45663b, false);
        f45662f = f.f45668b;
    }

    /* JADX INFO: renamed from: a */
    public static int m47959a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public static int m47960b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
