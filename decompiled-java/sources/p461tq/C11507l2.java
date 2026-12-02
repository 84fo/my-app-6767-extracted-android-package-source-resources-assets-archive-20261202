package p461tq;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ls.C7686g;
import ls.InterfaceC7687h;
import mq.AbstractC8181b0;
import mq.AbstractC8352y0;
import mq.C8268m0;
import mq.C8301q5;
import mq.InterfaceC8172a;
import mq.PoseConfigs;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p083dr.InterfaceC3895j;
import p137fq.C5415y1;
import p137fq.EnumC5381n0;
import p568xn.EnumC12881a;
import p571xq.C12928g;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11060v;

/* JADX INFO: renamed from: tq.l2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u001a#\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\f*\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aS\u0010 \u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b \u0010!¨\u0006\""}, m29992d2 = {"Lls/g;", "Lmq/y0;", BuildConfig.FLAVOR, "addCurrentState", "a", "(Lls/g;Z)Lmq/y0;", "Landroid/content/Context;", "context", "renderContext", "Lmq/q5$b;", "renderProps", "useVideoCapture", BuildConfig.FLAVOR, "d", "(Landroid/content/Context;Lls/g;Lmq/q5$b;Z)V", "c", "(Lmq/y0;)V", "Ldr/j;", "f", "(Lmq/y0;)Ldr/j;", "Lmq/t;", "poseConfigs", BuildConfig.FLAVOR, "Lmq/b0;", "selfies", BuildConfig.FLAVOR, "webRtcObjectId", "Lsn/v;", "cameraProperties", BuildConfig.FLAVOR, "startSelfieTimestamp", "backState", "e", "(Lls/g;Lmq/t;Ljava/util/List;Ljava/lang/String;Lsn/v;JLmq/y0;)Lmq/y0;", "selfie_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11507l2 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final AbstractC8352y0 m44903a(@NotNull C7686g<AbstractC8352y0> c7686g, boolean z10) {
        Intrinsics.checkNotNullParameter(c7686g, "<this>");
        if (z10) {
            return (AbstractC8352y0) c7686g.m31756i();
        }
        AbstractC8352y0 abstractC8352y0 = (AbstractC8352y0) c7686g.m31756i();
        if (abstractC8352y0 != null) {
            return abstractC8352y0.getBackState();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AbstractC8352y0 m44904b(C7686g c7686g, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return m44903a(c7686g, z10);
    }

    /* JADX INFO: renamed from: c */
    public static final void m44905c(@NotNull AbstractC8352y0 abstractC8352y0) {
        Intrinsics.checkNotNullParameter(abstractC8352y0, "<this>");
        Iterator<T> it = abstractC8352y0.mo33931w().iterator();
        while (it.hasNext()) {
            new File(((AbstractC8181b0) it.next()).getAbsoluteFilePath()).delete();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m44906d(@NotNull Context context, @NotNull C7686g<AbstractC8352y0> renderContext, @NotNull C8301q5.Input renderProps, boolean z10) {
        AbstractC8352y0 abstractC8352y0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderContext, "renderContext");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        EnumC5381n0 enumC5381n0 = EnumC5381n0.Camera;
        List listM30220p = C7220p.m30220p(enumC5381n0);
        if (z10 && C12928g.m49501f(context) && renderProps.getVideoCaptureConfig().getRecordAudio()) {
            listM30220p.add(EnumC5381n0.RecordAudio);
        }
        List<EnumC5381n0> listM24787a = C5415y1.m24787a(context, listM30220p);
        if (listM24787a.isEmpty() || (abstractC8352y0 = (AbstractC8352y0) renderContext.m31756i()) == null) {
            return;
        }
        if (abstractC8352y0 instanceof AbstractC8352y0.WaitForCameraFeed) {
            renderContext.m31762p(AbstractC8352y0.WaitForCameraFeed.m34025z((AbstractC8352y0.WaitForCameraFeed) abstractC8352y0, !listM24787a.contains(enumC5381n0), !listM24787a.contains(EnumC5381n0.RecordAudio), null, null, null, false, null, false, 252, null));
        } else {
            m44905c(abstractC8352y0);
            renderContext.m31762p(new AbstractC8352y0.RestartCamera(false, false, m44903a(renderContext, false), abstractC8352y0.getCameraFacingMode(), 3, null));
        }
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final AbstractC8352y0 m44907e(@NotNull C7686g<AbstractC8352y0> c7686g, @NotNull PoseConfigs poseConfigs, @NotNull List<? extends AbstractC8181b0> selfies, @Nullable String str, @NotNull C11060v cameraProperties, long j10, @Nullable AbstractC8352y0 abstractC8352y0) {
        Intrinsics.checkNotNullParameter(c7686g, "<this>");
        Intrinsics.checkNotNullParameter(poseConfigs, "poseConfigs");
        Intrinsics.checkNotNullParameter(selfies, "selfies");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        ArrayList arrayList = new ArrayList();
        for (Object obj : selfies) {
            AbstractC8181b0 abstractC8181b0 = (AbstractC8181b0) obj;
            if (abstractC8181b0 instanceof AbstractC8181b0.SelfieImage ? poseConfigs.m33901a(((AbstractC8181b0.SelfieImage) abstractC8181b0).getPose()).getAllowReview() : false) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
            if (interfaceC7687hM31756i != null) {
                return new AbstractC8352y0.Submit(selfies, str, cameraProperties, j10, abstractC8352y0, ((AbstractC8352y0) interfaceC7687hM31756i).getCameraFacingMode(), 0, null, 192, null);
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        InterfaceC7687h interfaceC7687hM31756i2 = c7686g.m31756i();
        if (interfaceC7687hM31756i2 != null) {
            return new AbstractC8352y0.j(selfies, arrayList, str, cameraProperties, j10, abstractC8352y0, ((AbstractC8352y0) interfaceC7687hM31756i2).getCameraFacingMode());
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: f */
    public static final InterfaceC3895j m44908f(@NotNull AbstractC8352y0 abstractC8352y0) {
        Intrinsics.checkNotNullParameter(abstractC8352y0, "<this>");
        if (abstractC8352y0 instanceof AbstractC8352y0.ShowInstructions) {
            return InterfaceC3895j.e.f16419a;
        }
        if (abstractC8352y0 instanceof AbstractC8352y0.ShowPoseHint) {
            EnumC12881a enumC12881aMo33184n = ((AbstractC8352y0.ShowPoseHint) abstractC8352y0).mo33184n();
            return new InterfaceC3895j.LeadInAnimation(enumC12881aMo33184n != null ? C8268m0.m33318a(enumC12881aMo33184n) : null);
        }
        if (abstractC8352y0 instanceof AbstractC8352y0.RestartCamera) {
            return new InterfaceC3895j.TakePhoto(null);
        }
        if (abstractC8352y0 instanceof AbstractC8352y0.AcquireNextPose) {
            return new InterfaceC3895j.LeadInAnimation(null);
        }
        if (abstractC8352y0 instanceof InterfaceC8172a) {
            EnumC12881a enumC12881aMo33184n2 = ((InterfaceC8172a) abstractC8352y0).mo33184n();
            return new InterfaceC3895j.TakePhoto(enumC12881aMo33184n2 != null ? C8268m0.m33318a(enumC12881aMo33184n2) : null);
        }
        if (abstractC8352y0 instanceof AbstractC8352y0.c) {
            return m44908f(((AbstractC8352y0.c) abstractC8352y0).getNextState());
        }
        if ((abstractC8352y0 instanceof AbstractC8352y0.FinalizeLocalVideoCapture) || (abstractC8352y0 instanceof AbstractC8352y0.g) || (abstractC8352y0 instanceof AbstractC8352y0.r)) {
            return InterfaceC3895j.b.f16416a;
        }
        if (abstractC8352y0 instanceof AbstractC8352y0.j) {
            return InterfaceC3895j.a.f16415a;
        }
        if (abstractC8352y0 instanceof AbstractC8352y0.Submit) {
            return InterfaceC3895j.d.f16418a;
        }
        if (abstractC8352y0 instanceof AbstractC8352y0.WaitForCameraFeed) {
            return new InterfaceC3895j.TakePhoto(null);
        }
        throw new C13944l();
    }
}
