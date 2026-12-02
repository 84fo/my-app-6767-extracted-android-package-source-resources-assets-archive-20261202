package sn;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p087dv.InterfaceC3937p0;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sn.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Ldv/p0;", "Lsn/y;", "Ldv/h;", "a", "(Ldv/p0;)Ldv/h;", "camera_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11034j {

    /* JADX INFO: renamed from: sn.j$a */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Ldv/i;", "Lsn/y;", "state", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;Lsn/y;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.CameraControllerKt$completeWhenClosed$1", m26366f = "CameraController.kt", m26367l = {MlKitException.MODEL_INCOMPATIBLE_WITH_TFLITE}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements InterfaceC10125n<InterfaceC3922i<? super InterfaceC11066y>, InterfaceC11066y, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f40856t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f40857u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f40858v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(3, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f40857u;
            InterfaceC11066y interfaceC11066y = (InterfaceC11066y) this.f40858v;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f40856t;
            boolean z10 = true;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f40857u = C6015l.m26378a(interfaceC3922i);
                this.f40858v = interfaceC11066y;
                this.f40856t = 1;
                if (interfaceC3922i.emit(interfaceC11066y, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            if ((interfaceC11066y instanceof InterfaceC11066y.Closed) && !((InterfaceC11066y.Closed) interfaceC11066y).getIsClosedDueToBadCameraConfiguration()) {
                z10 = false;
            }
            return C6005b.m26361a(z10);
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super InterfaceC11066y> interfaceC3922i, InterfaceC11066y interfaceC11066y, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            a aVar = new a(interfaceC4681b);
            aVar.f40857u = interfaceC3922i;
            aVar.f40858v = interfaceC11066y;
            return aVar.invokeSuspend(Unit.f28062a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC3920h<InterfaceC11066y> m43475a(@NotNull InterfaceC3937p0<? extends InterfaceC11066y> interfaceC3937p0) {
        Intrinsics.checkNotNullParameter(interfaceC3937p0, "<this>");
        return C3924j.m19999U(interfaceC3937p0, new a(null));
    }
}
