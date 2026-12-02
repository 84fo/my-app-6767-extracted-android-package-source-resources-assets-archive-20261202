package p095e5;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p122f5.C4940b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e5.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u00062\n\u0010\u000e\u001a\u00060\tj\u0002`\nH\u0007¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Le5/h;", BuildConfig.FLAVOR, "Lf5/b;", "impl", "<init>", "(Lf5/b;)V", BuildConfig.FLAVOR, "c", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "d", "(Landroid/os/Bundle;)V", "outBundle", "e", "a", "Lf5/b;", "Le5/f;", "b", "Le5/f;", "()Le5/f;", "savedStateRegistry", "savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C4071h {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4940b impl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4069f savedStateRegistry;

    /* JADX INFO: renamed from: e5.h$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Le5/h$a;", BuildConfig.FLAVOR, "<init>", "()V", "Le5/i;", "owner", "Le5/h;", "b", "(Le5/i;)Le5/h;", "savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static final Unit m20409c(InterfaceC4072i interfaceC4072i) {
            interfaceC4072i.mo3649a().mo3678a(new C4065b(interfaceC4072i));
            return Unit.f28062a;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C4071h m20410b(@NotNull final InterfaceC4072i owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new C4071h(new C4940b(owner, new Function0() { // from class: e5.g
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4071h.Companion.m20409c(owner);
                }
            }), null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C4071h(C4940b c4940b, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4940b);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C4071h m20403a(@NotNull InterfaceC4072i interfaceC4072i) {
        return INSTANCE.m20410b(interfaceC4072i);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C4069f getSavedStateRegistry() {
        return this.savedStateRegistry;
    }

    /* JADX INFO: renamed from: c */
    public final void m20405c() {
        this.impl.m23700f();
    }

    /* JADX INFO: renamed from: d */
    public final void m20406d(@Nullable Bundle savedState) {
        this.impl.m23701h(savedState);
    }

    /* JADX INFO: renamed from: e */
    public final void m20407e(@NotNull Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.impl.m23702i(outBundle);
    }

    public C4071h(C4940b c4940b) {
        this.impl = c4940b;
        this.savedStateRegistry = new C4069f(c4940b);
    }
}
