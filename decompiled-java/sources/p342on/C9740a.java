package p342on;

import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p095e5.C4069f;
import p095e5.C4071h;
import p095e5.InterfaceC4072i;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: on.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Lon/a;", "Le5/i;", "Landroidx/lifecycle/s;", BuildConfig.FLAVOR, "key", "lifecycleOwner", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/s;)V", "Landroidx/lifecycle/l;", "a", "()Landroidx/lifecycle/l;", "Le5/f;", "A", "()Le5/f;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Le5/h;", "Le5/h;", "b", "()Le5/h;", "controller", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C9740a implements InterfaceC4072i, InterfaceC0716s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String key;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC0716s f36558b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4071h controller;

    public C9740a(@NotNull String key, @NotNull InterfaceC0716s lifecycleOwner) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.key = key;
        this.f36558b = lifecycleOwner;
        C4071h c4071hM20403a = C4071h.m20403a(this);
        Intrinsics.checkNotNullExpressionValue(c4071hM20403a, "create(this)");
        this.controller = c4071hM20403a;
    }

    @Override // p095e5.InterfaceC4072i
    @NotNull
    /* JADX INFO: renamed from: A */
    public C4069f mo20176A() {
        C4069f savedStateRegistry = this.controller.getSavedStateRegistry();
        Intrinsics.checkNotNullExpressionValue(savedStateRegistry, "controller.savedStateRegistry");
        return savedStateRegistry;
    }

    @Override // androidx.p637lifecycle.InterfaceC0716s
    @NonNull
    @NotNull
    /* JADX INFO: renamed from: a */
    public AbstractC0702l mo3649a() {
        return this.f36558b.mo3649a();
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C4071h getController() {
        return this.controller;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getKey() {
        return this.key;
    }
}
