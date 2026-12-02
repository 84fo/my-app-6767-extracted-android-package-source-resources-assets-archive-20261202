package p205j0;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.view.SurfaceHolder;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p021b1.C1090g;
import p144g0.AbstractC5576w2;
import p144g0.C5488a2;
import p144g0.C5507f1;
import p233k0.EnumC6938b;
import p297n0.C8478g2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p433s0.C10858f;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j0.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u001f\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m29992d2 = {"Lj0/c;", BuildConfig.FLAVOR, "Ljava/lang/Class;", "surfaceClass", BuildConfig.FLAVOR, "defaultImageFormat", "<init>", "(Ljava/lang/String;ILjava/lang/Class;I)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Class;", "b", "()Ljava/lang/Class;", "I", "getDefaultImageFormat", "()I", "c", "d", "e", "f", "g", "h", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public enum EnumC6711c {
    PREVIEW(SurfaceHolder.class, 34),
    IMAGE_CAPTURE(null, Barcode.FORMAT_QR_CODE),
    VIDEO_CAPTURE(MediaCodec.class, 34),
    STREAM_SHARING(SurfaceTexture.class, 34),
    UNDEFINED(null, 34);


    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final Class<?> surfaceClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int defaultImageFormat;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ InterfaceC6361a f25884j = C6362b.m27375a(m28534a());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j0.c$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, m29992d2 = {"Lj0/c$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lg0/w2;", "Lj0/c;", "b", "(Lg0/w2;)Lj0/c;", "Ln0/i4;", "c", "(Ln0/i4;)Lj0/c;", "Lk0/b;", "a", "(Lg0/w2;)Lk0/b;", "useCase", BuildConfig.FLAVOR, "d", "(Lk0/b;Lg0/w2;)Z", "e", "(Lg0/w2;)Z", "f", "h", "g", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: j0.c$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
        public /* synthetic */ class C14115a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f25887a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f25888b;

            static {
                int[] iArr = new int[InterfaceC8498j4.b.values().length];
                try {
                    iArr[InterfaceC8498j4.b.IMAGE_CAPTURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InterfaceC8498j4.b.PREVIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[InterfaceC8498j4.b.VIDEO_CAPTURE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[InterfaceC8498j4.b.STREAM_SHARING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f25887a = iArr;
                int[] iArr2 = new int[EnumC6938b.values().length];
                try {
                    iArr2[EnumC6938b.DYNAMIC_RANGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[EnumC6938b.FPS_RANGE.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[EnumC6938b.VIDEO_STABILIZATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[EnumC6938b.IMAGE_FORMAT.ordinal()] = 4;
                } catch (NoSuchFieldError unused8) {
                }
                f25888b = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final EnumC6938b m28536a(@NotNull AbstractC5576w2 abstractC5576w2) {
            EnumC6938b next;
            Intrinsics.checkNotNullParameter(abstractC5576w2, "<this>");
            Iterator<EnumC6938b> it = EnumC6938b.m29098b().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (EnumC6711c.INSTANCE.m28539d(next, abstractC5576w2)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final EnumC6711c m28537b(@NotNull AbstractC5576w2 abstractC5576w2) {
            Intrinsics.checkNotNullParameter(abstractC5576w2, "<this>");
            if (abstractC5576w2 instanceof C5488a2) {
                return EnumC6711c.PREVIEW;
            }
            if (abstractC5576w2 instanceof C5507f1) {
                return EnumC6711c.IMAGE_CAPTURE;
            }
            if (C10858f.m42796e0(abstractC5576w2)) {
                return EnumC6711c.VIDEO_CAPTURE;
            }
            return abstractC5576w2 instanceof C1090g ? EnumC6711c.STREAM_SHARING : EnumC6711c.UNDEFINED;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final EnumC6711c m28538c(@NotNull InterfaceC8492i4<?> interfaceC8492i4) {
            Intrinsics.checkNotNullParameter(interfaceC8492i4, "<this>");
            int i10 = C14115a.f25887a[interfaceC8492i4.mo34921X().ordinal()];
            if (i10 == 1) {
                return EnumC6711c.IMAGE_CAPTURE;
            }
            if (i10 == 2) {
                return EnumC6711c.PREVIEW;
            }
            if (i10 != 3) {
                return i10 != 4 ? EnumC6711c.UNDEFINED : EnumC6711c.STREAM_SHARING;
            }
            return EnumC6711c.VIDEO_CAPTURE;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m28539d(EnumC6938b enumC6938b, AbstractC5576w2 abstractC5576w2) {
            int i10 = C14115a.f25888b[enumC6938b.ordinal()];
            if (i10 == 1) {
                return m28540e(abstractC5576w2);
            }
            if (i10 == 2) {
                return m28541f(abstractC5576w2);
            }
            if (i10 == 3) {
                return m28543h(abstractC5576w2);
            }
            if (i10 == 4) {
                return m28542g(abstractC5576w2);
            }
            throw new C13944l();
        }

        /* JADX INFO: renamed from: e */
        public final boolean m28540e(AbstractC5576w2 abstractC5576w2) {
            return abstractC5576w2.m25426e().m34858Q();
        }

        /* JADX INFO: renamed from: f */
        public final boolean m28541f(AbstractC5576w2 abstractC5576w2) {
            return abstractC5576w2.m25426e().m34923f0();
        }

        /* JADX INFO: renamed from: g */
        public final boolean m28542g(AbstractC5576w2 abstractC5576w2) {
            return abstractC5576w2.m25426e().mo34737a(C8478g2.f32397U);
        }

        /* JADX INFO: renamed from: h */
        public final boolean m28543h(AbstractC5576w2 abstractC5576w2) {
            return abstractC5576w2.m25426e().mo34737a(InterfaceC8492i4.f32465H) || abstractC5576w2.m25426e().mo34737a(InterfaceC8492i4.f32466I);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: j0.c$b */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25889a;

        static {
            int[] iArr = new int[EnumC6711c.values().length];
            try {
                iArr[EnumC6711c.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6711c.IMAGE_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6711c.VIDEO_CAPTURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6711c.STREAM_SHARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC6711c.UNDEFINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f25889a = iArr;
        }
    }

    EnumC6711c(Class cls, int i10) {
        this.surfaceClass = cls;
        this.defaultImageFormat = i10;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Class<?> m28535b() {
        return this.surfaceClass;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        int i10 = b.f25889a[ordinal()];
        if (i10 == 1) {
            return "Preview";
        }
        if (i10 == 2) {
            return "ImageCapture";
        }
        if (i10 == 3) {
            return "VideoCapture";
        }
        if (i10 == 4) {
            return "StreamSharing";
        }
        if (i10 == 5) {
            return "Undefined";
        }
        throw new C13944l();
    }
}
