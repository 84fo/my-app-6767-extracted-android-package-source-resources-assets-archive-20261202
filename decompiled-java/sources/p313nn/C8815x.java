package p313nn;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p575xu.InterfaceC12969c;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.x */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B%\b\u0002\u0012\u001a\u0010\u0005\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\u001a\u0010\u0005\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\b\"\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\tJ1\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\b\b\u0000\u0010\u000b*\u00020\n2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0005\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lnn/x;", "Lnn/d0;", BuildConfig.FLAVOR, "Lxu/c;", "Lnn/b0;", "bindings", "<init>", "(Ljava/util/Map;)V", BuildConfig.FLAVOR, "([Lnn/b0;)V", BuildConfig.FLAVOR, "RenderingT", "renderingType", "a", "(Lxu/c;)Lnn/b0;", "b", "Ljava/util/Map;", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8815x implements InterfaceC8788d0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC12969c<?>, InterfaceC8784b0<?>> bindings;

    /* JADX WARN: Multi-variable type inference failed */
    public C8815x(Map<InterfaceC12969c<?>, ? extends InterfaceC8784b0<?>> map) {
        this.bindings = map;
    }

    @Override // p313nn.InterfaceC8788d0
    @Nullable
    /* JADX INFO: renamed from: a */
    public <RenderingT> InterfaceC8784b0<RenderingT> mo36134a(@NotNull InterfaceC12969c<? extends RenderingT> renderingType) {
        Intrinsics.checkNotNullParameter(renderingType, "renderingType");
        Object obj = this.bindings.get(renderingType);
        if (obj instanceof InterfaceC8784b0) {
            return (InterfaceC8784b0) obj;
        }
        return null;
    }

    public C8815x(@NotNull InterfaceC8784b0<?>... bindings) {
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        ArrayList arrayList = new ArrayList(bindings.length);
        int length = bindings.length;
        int i10 = 0;
        int i11 = 0;
        while (i11 < length) {
            InterfaceC8784b0<?> interfaceC8784b0 = bindings[i11];
            i11++;
            arrayList.add(C13951s.m52708a(interfaceC8784b0.getType(), interfaceC8784b0));
        }
        Map mapM30128u = C7211k0.m30128u(arrayList);
        if (mapM30128u.keySet().size() == bindings.length) {
            this((Map<InterfaceC12969c<?>, ? extends InterfaceC8784b0<?>>) mapM30128u);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(bindings.length);
        int length2 = bindings.length;
        while (i10 < length2) {
            InterfaceC8784b0<?> interfaceC8784b1 = bindings[i10];
            i10++;
            arrayList2.add(interfaceC8784b1.getType());
        }
        sb2.append(arrayList2);
        sb2.append(" must not have duplicate entries.");
        throw new IllegalStateException(sb2.toString().toString());
    }
}
