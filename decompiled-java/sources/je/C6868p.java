package je;

import java.util.Iterator;

/* JADX INFO: renamed from: je.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C6868p {

    /* JADX INFO: renamed from: a */
    public final AbstractC6856d f27057a;

    /* JADX INFO: renamed from: b */
    public final boolean f27058b;

    /* JADX INFO: renamed from: c */
    public final e f27059c;

    /* JADX INFO: renamed from: d */
    public final int f27060d;

    /* JADX INFO: renamed from: je.p$a */
    public class a implements e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC6856d f27061a;

        /* JADX INFO: renamed from: je.p$a$a, reason: collision with other inner class name */
        public class C14118a extends d {
            public C14118a(C6868p c6868p, CharSequence charSequence) {
                super(c6868p, charSequence);
            }

            @Override // je.C6868p.d
            /* JADX INFO: renamed from: g */
            public int mo28886g(int i10) {
                return i10 + 1;
            }

            @Override // je.C6868p.d
            /* JADX INFO: renamed from: h */
            public int mo28887h(int i10) {
                return a.this.f27061a.mo28834b(this.f27067c, i10);
            }
        }

        public a(AbstractC6856d abstractC6856d) {
            this.f27061a = abstractC6856d;
        }

        @Override // je.C6868p.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d mo28884a(C6868p c6868p, CharSequence charSequence) {
            return new C14118a(c6868p, charSequence);
        }
    }

    /* JADX INFO: renamed from: je.p$b */
    public class b implements e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f27063a;

        /* JADX INFO: renamed from: je.p$b$a */
        public class a extends d {
            public a(C6868p c6868p, CharSequence charSequence) {
                super(c6868p, charSequence);
            }

            @Override // je.C6868p.d
            /* JADX INFO: renamed from: g */
            public int mo28886g(int i10) {
                return i10;
            }

            @Override // je.C6868p.d
            /* JADX INFO: renamed from: h */
            public int mo28887h(int i10) {
                int i11 = i10 + b.this.f27063a;
                if (i11 < this.f27067c.length()) {
                    return i11;
                }
                return -1;
            }
        }

        public b(int i10) {
            this.f27063a = i10;
        }

        @Override // je.C6868p.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d mo28884a(C6868p c6868p, CharSequence charSequence) {
            return new a(c6868p, charSequence);
        }
    }

    /* JADX INFO: renamed from: je.p$c */
    public class c implements Iterable<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CharSequence f27065a;

        public c(CharSequence charSequence) {
            this.f27065a = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return C6868p.this.m28883i(this.f27065a);
        }

        public String toString() {
            C6859g c6859gM28836d = C6859g.m28836d(", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            StringBuilder sbM28838b = c6859gM28836d.m28838b(sb2, this);
            sbM28838b.append(']');
            return sbM28838b.toString();
        }
    }

    /* JADX INFO: renamed from: je.p$d */
    public static abstract class d extends AbstractC6854b<String> {

        /* JADX INFO: renamed from: c */
        public final CharSequence f27067c;

        /* JADX INFO: renamed from: d */
        public final AbstractC6856d f27068d;

        /* JADX INFO: renamed from: e */
        public final boolean f27069e;

        /* JADX INFO: renamed from: f */
        public int f27070f = 0;

        /* JADX INFO: renamed from: g */
        public int f27071g;

        public d(C6868p c6868p, CharSequence charSequence) {
            this.f27068d = c6868p.f27057a;
            this.f27069e = c6868p.f27058b;
            this.f27071g = c6868p.f27060d;
            this.f27067c = charSequence;
        }

        @Override // je.AbstractC6854b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String mo28823b() {
            int i10 = this.f27070f;
            while (true) {
                int i11 = this.f27070f;
                if (i11 == -1) {
                    return m28824d();
                }
                int iMo28887h = mo28887h(i11);
                if (iMo28887h == -1) {
                    iMo28887h = this.f27067c.length();
                    this.f27070f = -1;
                } else {
                    this.f27070f = mo28886g(iMo28887h);
                }
                int i12 = this.f27070f;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f27070f = i13;
                    if (i13 > this.f27067c.length()) {
                        this.f27070f = -1;
                    }
                } else {
                    while (i10 < iMo28887h && this.f27068d.mo28835d(this.f27067c.charAt(i10))) {
                        i10++;
                    }
                    while (iMo28887h > i10 && this.f27068d.mo28835d(this.f27067c.charAt(iMo28887h - 1))) {
                        iMo28887h--;
                    }
                    if (!this.f27069e || i10 != iMo28887h) {
                        int i14 = this.f27071g;
                        if (i14 == 1) {
                            iMo28887h = this.f27067c.length();
                            this.f27070f = -1;
                            while (iMo28887h > i10 && this.f27068d.mo28835d(this.f27067c.charAt(iMo28887h - 1))) {
                                iMo28887h--;
                            }
                        } else {
                            this.f27071g = i14 - 1;
                        }
                        return this.f27067c.subSequence(i10, iMo28887h).toString();
                    }
                    i10 = this.f27070f;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public abstract int mo28886g(int i10);

        /* JADX INFO: renamed from: h */
        public abstract int mo28887h(int i10);
    }

    /* JADX INFO: renamed from: je.p$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        Iterator<String> mo28884a(C6868p c6868p, CharSequence charSequence);
    }

    public C6868p(e eVar) {
        this(eVar, false, AbstractC6856d.m28832e(), Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: e */
    public static C6868p m28879e(int i10) {
        C6866n.m28859e(i10 > 0, "The length may not be less than 1");
        return new C6868p(new b(i10));
    }

    /* JADX INFO: renamed from: f */
    public static C6868p m28880f(char c10) {
        return m28881g(AbstractC6856d.m28831c(c10));
    }

    /* JADX INFO: renamed from: g */
    public static C6868p m28881g(AbstractC6856d abstractC6856d) {
        C6866n.m28866l(abstractC6856d);
        return new C6868p(new a(abstractC6856d));
    }

    /* JADX INFO: renamed from: h */
    public Iterable<String> m28882h(CharSequence charSequence) {
        C6866n.m28866l(charSequence);
        return new c(charSequence);
    }

    /* JADX INFO: renamed from: i */
    public final Iterator<String> m28883i(CharSequence charSequence) {
        return this.f27059c.mo28884a(this, charSequence);
    }

    public C6868p(e eVar, boolean z10, AbstractC6856d abstractC6856d, int i10) {
        this.f27059c = eVar;
        this.f27058b = z10;
        this.f27057a = abstractC6856d;
        this.f27060d = i10;
    }
}
