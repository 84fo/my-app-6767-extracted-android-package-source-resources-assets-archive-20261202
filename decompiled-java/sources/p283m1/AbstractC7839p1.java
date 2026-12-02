package p283m1;

import android.media.MediaFormat;
import android.util.Size;
import p297n0.EnumC8444a4;

/* JADX INFO: renamed from: m1.p1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7839p1 implements InterfaceC7831n {

    /* JADX INFO: renamed from: m1.p1$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC7839p1 mo32151a();

        /* JADX INFO: renamed from: b */
        public abstract a mo32152b(int i10);

        /* JADX INFO: renamed from: c */
        public abstract a mo32153c(int i10);

        /* JADX INFO: renamed from: d */
        public abstract a mo32154d(int i10);

        /* JADX INFO: renamed from: e */
        public abstract a mo32155e(AbstractC7842q1 abstractC7842q1);

        /* JADX INFO: renamed from: f */
        public abstract a mo32156f(int i10);

        /* JADX INFO: renamed from: g */
        public abstract a mo32157g(int i10);

        /* JADX INFO: renamed from: h */
        public abstract a mo32158h(EnumC8444a4 enumC8444a4);

        /* JADX INFO: renamed from: i */
        public abstract a mo32159i(String str);

        /* JADX INFO: renamed from: j */
        public abstract a mo32160j(int i10);

        /* JADX INFO: renamed from: k */
        public abstract a mo32161k(Size size);
    }

    /* JADX INFO: renamed from: d */
    public static a m32297d() {
        return new C7801d.b().mo32160j(-1).mo32157g(1).mo32154d(2130708361).mo32155e(AbstractC7842q1.f29727a);
    }

    @Override // p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: a */
    public MediaFormat mo32125a() {
        Size sizeMo32149l = mo32149l();
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(mo32126b(), sizeMo32149l.getWidth(), sizeMo32149l.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", mo32144g());
        mediaFormatCreateVideoFormat.setInteger("bitrate", mo32142e());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", mo32146i());
        if (mo32146i() != mo32143f()) {
            mediaFormatCreateVideoFormat.setInteger("operating-rate", mo32143f());
            mediaFormatCreateVideoFormat.setInteger("priority", 0);
        }
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", mo32147j());
        if (mo32148k() != -1) {
            mediaFormatCreateVideoFormat.setInteger("profile", mo32148k());
        }
        AbstractC7842q1 abstractC7842q1Mo32145h = mo32145h();
        if (abstractC7842q1Mo32145h.mo32164c() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-standard", abstractC7842q1Mo32145h.mo32164c());
        }
        if (abstractC7842q1Mo32145h.mo32165d() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-transfer", abstractC7842q1Mo32145h.mo32165d());
        }
        if (abstractC7842q1Mo32145h.mo32163b() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-range", abstractC7842q1Mo32145h.mo32163b());
        }
        return mediaFormatCreateVideoFormat;
    }

    @Override // p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: b */
    public abstract String mo32126b();

    @Override // p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: c */
    public abstract EnumC8444a4 mo32127c();

    /* JADX INFO: renamed from: e */
    public abstract int mo32142e();

    /* JADX INFO: renamed from: f */
    public abstract int mo32143f();

    /* JADX INFO: renamed from: g */
    public abstract int mo32144g();

    /* JADX INFO: renamed from: h */
    public abstract AbstractC7842q1 mo32145h();

    /* JADX INFO: renamed from: i */
    public abstract int mo32146i();

    /* JADX INFO: renamed from: j */
    public abstract int mo32147j();

    /* JADX INFO: renamed from: k */
    public abstract int mo32148k();

    /* JADX INFO: renamed from: l */
    public abstract Size mo32149l();

    /* JADX INFO: renamed from: m */
    public abstract a mo32150m();
}
