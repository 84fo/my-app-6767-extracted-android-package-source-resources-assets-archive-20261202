package p313nn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;

/* JADX INFO: renamed from: nn.d0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J1\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\"\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lnn/d0;", BuildConfig.FLAVOR, "RenderingT", "Lxu/c;", "renderingType", "Lnn/b0;", "a", "(Lxu/c;)Lnn/b0;", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public interface InterfaceC8788d0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f33515b;

    /* JADX INFO: renamed from: nn.d0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m29992d2 = {"Lnn/d0$a;", "Lnn/a0;", "Lnn/d0;", "<init>", "()V", "b", "()Lnn/d0;", "default", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion extends ViewEnvironmentKey<InterfaceC8788d0> {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ Companion f33515b = new Companion();

        public Companion() {
            super(C7252d0.m30323b(InterfaceC8788d0.class));
        }

        @Override // p313nn.ViewEnvironmentKey
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC8788d0 mo29016a() {
            return C8790e0.m36139a();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    <RenderingT> InterfaceC8784b0<RenderingT> mo36134a(@NotNull InterfaceC12969c<? extends RenderingT> renderingType);
}
