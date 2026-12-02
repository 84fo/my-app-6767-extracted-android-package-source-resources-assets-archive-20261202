package p125f8;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wf.InterfaceC12576d;

/* JADX INFO: renamed from: f8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4981d {

    /* JADX INFO: renamed from: c */
    public static final C4981d f20190c = new a().m23830a();

    /* JADX INFO: renamed from: a */
    public final String f20191a;

    /* JADX INFO: renamed from: b */
    public final List<C4980c> f20192b;

    /* JADX INFO: renamed from: f8.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f20193a = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: b */
        public List<C4980c> f20194b = new ArrayList();

        /* JADX INFO: renamed from: a */
        public C4981d m23830a() {
            return new C4981d(this.f20193a, Collections.unmodifiableList(this.f20194b));
        }

        /* JADX INFO: renamed from: b */
        public a m23831b(List<C4980c> list) {
            this.f20194b = list;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m23832c(String str) {
            this.f20193a = str;
            return this;
        }
    }

    public C4981d(String str, List<C4980c> list) {
        this.f20191a = str;
        this.f20192b = list;
    }

    /* JADX INFO: renamed from: c */
    public static a m23827c() {
        return new a();
    }

    @InterfaceC12576d(tag = 2)
    /* JADX INFO: renamed from: a */
    public List<C4980c> m23828a() {
        return this.f20192b;
    }

    @InterfaceC12576d(tag = 1)
    /* JADX INFO: renamed from: b */
    public String m23829b() {
        return this.f20191a;
    }
}
