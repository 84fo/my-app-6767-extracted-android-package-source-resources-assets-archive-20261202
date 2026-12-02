package p125f8;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p044c8.AbstractC1506l;
import wf.InterfaceC12576d;

/* JADX INFO: renamed from: f8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4978a {

    /* JADX INFO: renamed from: e */
    public static final C4978a f20164e = new a().m23813b();

    /* JADX INFO: renamed from: a */
    public final C4983f f20165a;

    /* JADX INFO: renamed from: b */
    public final List<C4981d> f20166b;

    /* JADX INFO: renamed from: c */
    public final C4979b f20167c;

    /* JADX INFO: renamed from: d */
    public final String f20168d;

    /* JADX INFO: renamed from: f8.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C4983f f20169a = null;

        /* JADX INFO: renamed from: b */
        public List<C4981d> f20170b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public C4979b f20171c = null;

        /* JADX INFO: renamed from: d */
        public String f20172d = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: a */
        public a m23812a(C4981d c4981d) {
            this.f20170b.add(c4981d);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C4978a m23813b() {
            return new C4978a(this.f20169a, Collections.unmodifiableList(this.f20170b), this.f20171c, this.f20172d);
        }

        /* JADX INFO: renamed from: c */
        public a m23814c(String str) {
            this.f20172d = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m23815d(C4979b c4979b) {
            this.f20171c = c4979b;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m23816e(C4983f c4983f) {
            this.f20169a = c4983f;
            return this;
        }
    }

    public C4978a(C4983f c4983f, List<C4981d> list, C4979b c4979b, String str) {
        this.f20165a = c4983f;
        this.f20166b = list;
        this.f20167c = c4979b;
        this.f20168d = str;
    }

    /* JADX INFO: renamed from: e */
    public static a m23806e() {
        return new a();
    }

    @InterfaceC12576d(tag = 4)
    /* JADX INFO: renamed from: a */
    public String m23807a() {
        return this.f20168d;
    }

    @InterfaceC12576d(tag = 3)
    /* JADX INFO: renamed from: b */
    public C4979b m23808b() {
        return this.f20167c;
    }

    @InterfaceC12576d(tag = 2)
    /* JADX INFO: renamed from: c */
    public List<C4981d> m23809c() {
        return this.f20166b;
    }

    @InterfaceC12576d(tag = 1)
    /* JADX INFO: renamed from: d */
    public C4983f m23810d() {
        return this.f20165a;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m23811f() {
        return AbstractC1506l.m8215a(this);
    }
}
