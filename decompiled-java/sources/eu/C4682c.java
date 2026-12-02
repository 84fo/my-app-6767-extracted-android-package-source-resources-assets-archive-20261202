package eu;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p140fu.C5446b;
import p634zt.C13946n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eu.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"R", "T", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "receiver", "completion", BuildConfig.FLAVOR, "a", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Leu/b;)V", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4682c {
    /* JADX INFO: renamed from: a */
    public static final <R, T> void m22248a(@NotNull Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> function2, R r10, @NotNull InterfaceC4681b<? super T> completion) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        C5446b.m24841c(C5446b.m24839a(function2, r10, completion)).resumeWith(C13946n.m52691b(Unit.f28062a));
    }
}
