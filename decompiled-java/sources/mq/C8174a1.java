package mq;

import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mq.a1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Selfie$CaptureMethod;", "Lmq/z0;", "a", "(Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Selfie$CaptureMethod;)Lmq/z0;", "selfie_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8174a1 {

    /* JADX INFO: renamed from: mq.a1$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30512a;

        static {
            int[] iArr = new int[NextStep.Selfie.CaptureMethod.values().length];
            try {
                iArr[NextStep.Selfie.CaptureMethod.ONLY_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NextStep.Selfie.CaptureMethod.PROFILE_AND_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NextStep.Selfie.CaptureMethod.CONFIGURABLE_POSES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30512a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8359z0 m33188a(@NotNull NextStep.Selfie.CaptureMethod captureMethod) {
        Intrinsics.checkNotNullParameter(captureMethod, "<this>");
        int i10 = a.f30512a[captureMethod.ordinal()];
        if (i10 == 1) {
            return InterfaceC8359z0.a.f31625a;
        }
        if (i10 == 2) {
            return InterfaceC8359z0.c.f31627a;
        }
        if (i10 == 3) {
            return InterfaceC8359z0.b.f31626a;
        }
        throw new C13944l();
    }
}
