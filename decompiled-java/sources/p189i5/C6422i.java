package p189i5;

import org.jetbrains.annotations.NotNull;
import p164h5.InterfaceC6100d;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i5.i */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Li5/i;", "Lh5/d$c;", "<init>", "()V", "Lh5/d$b;", "configuration", "Lh5/d;", "a", "(Lh5/d$b;)Lh5/d;", "sqlite-framework"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6422i implements InterfaceC6100d.c {
    @Override // p164h5.InterfaceC6100d.c
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC6100d mo8108a(@NotNull InterfaceC6100d.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C6420g(configuration.context, configuration.name, configuration.callback, configuration.useNoBackupDirectory, configuration.allowDataLossOnRecovery);
    }
}
