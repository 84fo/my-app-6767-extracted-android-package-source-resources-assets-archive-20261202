package jo;

import java.util.BitSet;

/* JADX INFO: renamed from: jo.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6899a implements InterfaceC6901c {

    /* JADX INFO: renamed from: a */
    public final BitSet f27179a;

    /* JADX INFO: renamed from: jo.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final BitSet f27180a;

        /* JADX INFO: renamed from: b */
        public C6899a m28999b() {
            return new C6899a(this);
        }

        /* JADX INFO: renamed from: c */
        public a m29000c(char c10) {
            if (c10 > 127) {
                throw new IllegalArgumentException("Can only match ASCII characters");
            }
            this.f27180a.set(c10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m29001d(char c10, char c11) {
            while (c10 <= c11) {
                m29000c(c10);
                c10 = (char) (c10 + 1);
            }
            return this;
        }

        public a(BitSet bitSet) {
            this.f27180a = bitSet;
        }
    }

    /* JADX INFO: renamed from: b */
    public static a m28995b() {
        return new a(new BitSet());
    }

    @Override // jo.InterfaceC6901c
    /* JADX INFO: renamed from: a */
    public boolean mo28996a(char c10) {
        return this.f27179a.get(c10);
    }

    /* JADX INFO: renamed from: c */
    public a m28997c() {
        return new a((BitSet) this.f27179a.clone());
    }

    public C6899a(a aVar) {
        this.f27179a = aVar.f27180a;
    }
}
