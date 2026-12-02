package p443sp;

import p457tb.InterfaceC11284g;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sp.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* synthetic */ class C11072b implements InterfaceC11284g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Function1 f41074a;

    public C11072b(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f41074a = function;
    }

    @Override // p457tb.InterfaceC11284g
    public final /* synthetic */ void onSuccess(Object obj) {
        this.f41074a.invoke(obj);
    }
}
