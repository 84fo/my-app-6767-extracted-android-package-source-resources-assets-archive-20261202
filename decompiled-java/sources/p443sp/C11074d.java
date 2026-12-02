package p443sp;

import android.content.Context;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import org.jetbrains.annotations.NotNull;
import p502vd.InterfaceC12032c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sp.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lsp/d;", "Lsp/f;", "<init>", "()V", "Landroid/content/Context;", "context", "Lvd/c;", "create", "(Landroid/content/Context;)Lvd/c;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11074d implements InterfaceC11076f {
    @Override // p443sp.InterfaceC11076f
    @NotNull
    public InterfaceC12032c create(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC12032c interfaceC12032cM13707a = IntegrityManagerFactory.m13707a(context);
        Intrinsics.checkNotNullExpressionValue(interfaceC12032cM13707a, "createStandard(...)");
        return interfaceC12032cM13707a;
    }
}
