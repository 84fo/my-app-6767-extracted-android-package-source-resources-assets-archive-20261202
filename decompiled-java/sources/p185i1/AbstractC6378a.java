package p185i1;

import android.annotation.SuppressLint;
import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: i1.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6378a {

    /* JADX INFO: renamed from: a */
    public static final List<Integer> f24703a = Collections.unmodifiableList(Arrays.asList(192000, 48000, 44100, 24000, 22050, 16000, 12000, 11025, 8000, 4800));

    /* JADX INFO: renamed from: i1.a$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC6378a mo27401a();

        /* JADX INFO: renamed from: b */
        public final AbstractC6378a m27402b() {
            AbstractC6378a abstractC6378aMo27401a = mo27401a();
            int iMo27396c = abstractC6378aMo27401a.mo27396c();
            String str = BuildConfig.FLAVOR;
            if (iMo27396c == -1) {
                str = BuildConfig.FLAVOR + " audioSource";
            }
            if (abstractC6378aMo27401a.mo27398e() <= 0) {
                str = str + " captureSampleRate";
            }
            if (abstractC6378aMo27401a.mo27400g() <= 0) {
                str = str + " encodeSampleRate";
            }
            if (abstractC6378aMo27401a.mo27399f() <= 0) {
                str = str + " channelCount";
            }
            if (abstractC6378aMo27401a.mo27395b() == -1) {
                str = str + " audioFormat";
            }
            if (str.isEmpty()) {
                return abstractC6378aMo27401a;
            }
            throw new IllegalArgumentException("Required settings missing or non-positive:" + str);
        }

        /* JADX INFO: renamed from: c */
        public abstract a mo27403c(int i10);

        /* JADX INFO: renamed from: d */
        public abstract a mo27404d(int i10);

        /* JADX INFO: renamed from: e */
        public abstract a mo27405e(int i10);

        /* JADX INFO: renamed from: f */
        public abstract a mo27406f(int i10);

        /* JADX INFO: renamed from: g */
        public abstract a mo27407g(int i10);
    }

    @SuppressLint({"Range"})
    /* JADX INFO: renamed from: a */
    public static a m27394a() {
        return new C6403u.b().mo27404d(-1).mo27405e(-1).mo27407g(-1).mo27406f(-1).mo27403c(-1);
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo27395b();

    /* JADX INFO: renamed from: c */
    public abstract int mo27396c();

    /* JADX INFO: renamed from: d */
    public int m27397d() {
        return C6402t.m27492f(mo27395b(), mo27399f());
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo27398e();

    /* JADX INFO: renamed from: f */
    public abstract int mo27399f();

    /* JADX INFO: renamed from: g */
    public abstract int mo27400g();
}
