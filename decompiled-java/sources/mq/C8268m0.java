package mq;

import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import er.C4468c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import p428rq.PoseInfo;
import p568xn.EnumC12881a;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11018d1;

/* JADX INFO: renamed from: mq.m0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u0010\u001a\u00020\u0001*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lsn/d1;", "Lxn/a;", "d", "(Lsn/d1;)Lxn/a;", BuildConfig.FLAVOR, "a", "(Lxn/a;)Ljava/lang/String;", "Ler/c;", "sdkFilesManager", "Lrq/a;", "poseInfo", "Lzt/n;", "Lmq/b0;", "b", "(Lsn/d1;Ler/c;Lrq/a;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Selfie$SelfiePose;", "c", "(Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Selfie$SelfiePose;)Lxn/a;", "selfie_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8268m0 {

    /* JADX INFO: renamed from: mq.m0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30777a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f30778b;

        static {
            int[] iArr = new int[EnumC12881a.values().length];
            try {
                iArr[EnumC12881a.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12881a.Left.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12881a.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12881a.Up.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC12881a.Down.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f30777a = iArr;
            int[] iArr2 = new int[NextStep.Selfie.SelfiePose.values().length];
            try {
                iArr2[NextStep.Selfie.SelfiePose.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[NextStep.Selfie.SelfiePose.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[NextStep.Selfie.SelfiePose.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[NextStep.Selfie.SelfiePose.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[NextStep.Selfie.SelfiePose.DOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            f30778b = iArr2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m33318a(@NotNull EnumC12881a enumC12881a) {
        Intrinsics.checkNotNullParameter(enumC12881a, "<this>");
        int i10 = a.f30777a[enumC12881a.ordinal()];
        if (i10 == 1) {
            return "center";
        }
        if (i10 == 2) {
            return "left";
        }
        if (i10 == 3) {
            return "right";
        }
        if (i10 == 4) {
            return "up";
        }
        if (i10 == 5) {
            return "down";
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Object m33319b(@NotNull AbstractC11018d1 abstractC11018d1, @NotNull C4468c sdkFilesManager, @NotNull PoseInfo poseInfo) {
        Intrinsics.checkNotNullParameter(abstractC11018d1, "<this>");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        Intrinsics.checkNotNullParameter(poseInfo, "poseInfo");
        Bitmap bitmap = abstractC11018d1.getBitmap();
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                File fileM21649e = sdkFilesManager.m21649e("jpg");
                FileOutputStream fileOutputStream = new FileOutputStream(fileM21649e);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                    C7713c.m31849a(fileOutputStream, null);
                    C13946n.Companion companion = C13946n.INSTANCE;
                    String absolutePath = fileM21649e.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    Object objM52691b = C13946n.m52691b(new AbstractC8181b0.SelfieImage(absolutePath, AbstractC8181b0.a.AUTO, m33321d(abstractC11018d1), jCurrentTimeMillis, poseInfo.getToken()));
                    bitmap.recycle();
                    return objM52691b;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (IOException e10) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                Object objM52691b2 = C13946n.m52691b(C13947o.m52700a(e10));
                bitmap.recycle();
                return objM52691b2;
            }
        } catch (Throwable th4) {
            bitmap.recycle();
            throw th4;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final EnumC12881a m33320c(@NotNull NextStep.Selfie.SelfiePose selfiePose) {
        Intrinsics.checkNotNullParameter(selfiePose, "<this>");
        int i10 = a.f30778b[selfiePose.ordinal()];
        if (i10 == 1) {
            return EnumC12881a.Center;
        }
        if (i10 == 2) {
            return EnumC12881a.Left;
        }
        if (i10 == 3) {
            return EnumC12881a.Right;
        }
        if (i10 == 4) {
            return EnumC12881a.Up;
        }
        if (i10 == 5) {
            return EnumC12881a.Down;
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final EnumC12881a m33321d(@NotNull AbstractC11018d1 abstractC11018d1) {
        Intrinsics.checkNotNullParameter(abstractC11018d1, "<this>");
        if (abstractC11018d1 instanceof AbstractC11018d1.a) {
            return EnumC12881a.Center;
        }
        if (abstractC11018d1 instanceof AbstractC11018d1.c) {
            return EnumC12881a.Left;
        }
        if (abstractC11018d1 instanceof AbstractC11018d1.d) {
            return EnumC12881a.Right;
        }
        if (abstractC11018d1 instanceof AbstractC11018d1.e) {
            return EnumC12881a.Up;
        }
        if (abstractC11018d1 instanceof AbstractC11018d1.b) {
            return EnumC12881a.Down;
        }
        throw new C13944l();
    }
}
