package mq;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p568xn.EnumC12881a;
import p568xn.EnumC12883c;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mq.b1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0018\u0010\f\u001a\u00020\t*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lxn/c;", "Lmq/q5$b$b;", "strings", "Lxn/a;", "pose", BuildConfig.FLAVOR, "b", "(Lxn/c;Lmq/q5$b$b;Lxn/a;)Ljava/lang/String;", "Lmq/q5$b;", BuildConfig.FLAVOR, "a", "(Lmq/q5$b;)J", "captureCountdownTickMillis", "selfie_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8182b1 {

    /* JADX INFO: renamed from: mq.b1$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30538a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f30539b;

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
            f30538a = iArr;
            int[] iArr2 = new int[EnumC12883c.values().length];
            try {
                iArr2[EnumC12883c.FaceNotCentered.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC12883c.FaceTooClose.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC12883c.FaceTooFar.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC12883c.MultipleFaces.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC12883c.IncompleteFace.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC12883c.FaceNotFound.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC12883c.IncorrectPose.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC12883c.FaceDetectionUnsupported.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[EnumC12883c.Other.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            f30539b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m33202a(@NotNull C8301q5.Input input) {
        Intrinsics.checkNotNullParameter(input, "<this>");
        return 1000L;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final String m33203b(@NotNull EnumC12883c enumC12883c, @NotNull C8301q5.Input.Strings strings, @NotNull EnumC12881a pose) {
        Intrinsics.checkNotNullParameter(enumC12883c, "<this>");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(pose, "pose");
        switch (a.f30539b[enumC12883c.ordinal()]) {
            case 1:
                return strings.getSelfieHintCenterFace();
            case 2:
                return strings.getSelfieHintFaceTooClose();
            case 3:
                return strings.getSelfieHintFaceTooFar();
            case 4:
                return strings.getSelfieHintMultipleFaces();
            case 5:
                return strings.getSelfieHintFaceIncomplete();
            case 6:
                return strings.getSelfieHintCenterFace();
            case 7:
                int i10 = a.f30538a[pose.ordinal()];
                if (i10 == 1) {
                    return strings.getSelfieHintPoseNotCentered();
                }
                if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
                    return null;
                }
                throw new C13944l();
            case 8:
                return strings.getSelfieHintCenterFace();
            case 9:
                return strings.getSelfieHintCenterFace();
            default:
                throw new C13944l();
        }
    }
}
