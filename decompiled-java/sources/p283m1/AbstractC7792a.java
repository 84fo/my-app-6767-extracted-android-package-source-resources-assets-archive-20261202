package p283m1;

import android.media.MediaFormat;
import java.util.Objects;
import p297n0.EnumC8444a4;

/* JADX INFO: renamed from: m1.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7792a implements InterfaceC7831n {

    /* JADX INFO: renamed from: m1.a$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC7792a mo32133a();

        /* JADX INFO: renamed from: b */
        public AbstractC7792a m32134b() {
            AbstractC7792a abstractC7792aMo32133a = mo32133a();
            if (Objects.equals(abstractC7792aMo32133a.mo32126b(), "audio/mp4a-latm") && abstractC7792aMo32133a.mo32132i() == -1) {
                throw new IllegalArgumentException("Encoder mime set to AAC, but no AAC profile was provided.");
            }
            return abstractC7792aMo32133a;
        }

        /* JADX INFO: renamed from: c */
        public abstract a mo32135c(int i10);

        /* JADX INFO: renamed from: d */
        public abstract a mo32136d(int i10);

        /* JADX INFO: renamed from: e */
        public abstract a mo32137e(int i10);

        /* JADX INFO: renamed from: f */
        public abstract a mo32138f(int i10);

        /* JADX INFO: renamed from: g */
        public abstract a mo32139g(EnumC8444a4 enumC8444a4);

        /* JADX INFO: renamed from: h */
        public abstract a mo32140h(String str);

        /* JADX INFO: renamed from: i */
        public abstract a mo32141i(int i10);
    }

    /* JADX INFO: renamed from: d */
    public static a m32124d() {
        return new C7798c.b().mo32141i(-1);
    }

    @Override // p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: a */
    public MediaFormat mo32125a() {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(mo32126b(), mo32131h(), mo32130g());
        mediaFormatCreateAudioFormat.setInteger("bitrate", mo32128e());
        if (mo32132i() != -1) {
            if (mo32126b().equals("audio/mp4a-latm")) {
                mediaFormatCreateAudioFormat.setInteger("aac-profile", mo32132i());
                return mediaFormatCreateAudioFormat;
            }
            mediaFormatCreateAudioFormat.setInteger("profile", mo32132i());
        }
        return mediaFormatCreateAudioFormat;
    }

    @Override // p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: b */
    public abstract String mo32126b();

    @Override // p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: c */
    public abstract EnumC8444a4 mo32127c();

    /* JADX INFO: renamed from: e */
    public abstract int mo32128e();

    /* JADX INFO: renamed from: f */
    public abstract int mo32129f();

    /* JADX INFO: renamed from: g */
    public abstract int mo32130g();

    /* JADX INFO: renamed from: h */
    public abstract int mo32131h();

    /* JADX INFO: renamed from: i */
    public abstract int mo32132i();
}
