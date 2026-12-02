package p083dr;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dr.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\t\u0007\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m29992d2 = {"Ldr/i;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "stepName", "f", "g", "d", "b", "e", "c", "Ldr/i$a;", "Ldr/i$b;", "Ldr/i$c;", "Ldr/i$d;", "Ldr/i$e;", "Ldr/i$f;", "Ldr/i$g;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC3894i {

    /* JADX INFO: renamed from: dr.i$a */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m29992d2 = {"Ldr/i$a;", "Ldr/i;", BuildConfig.FLAVOR, "stepName", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class a extends AbstractC3894i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String stepName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String stepName) {
            super(null);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            this.stepName = stepName;
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getStepName() {
            return this.stepName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && Intrinsics.m30301c(this.stepName, ((a) other).stepName);
        }

        public int hashCode() {
            return this.stepName.hashCode();
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        public String toString() {
            return super.toString() + "/verify-with-persona/passkey-registration";
        }
    }

    /* JADX INFO: renamed from: dr.i$b */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Ldr/i$b;", "Ldr/i;", BuildConfig.FLAVOR, "stepName", "Ldr/b;", "subPage", "<init>", "(Ljava/lang/String;Ldr/b;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ldr/b;", "getSubPage", "()Ldr/b;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class b extends AbstractC3894i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String stepName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC3887b subPage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String stepName, @NotNull InterfaceC3887b subPage) {
            super(null);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(subPage, "subPage");
            this.stepName = stepName;
            this.subPage = subPage;
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getStepName() {
            return this.stepName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.m30301c(this.stepName, bVar.stepName) && Intrinsics.m30301c(this.subPage, bVar.subPage);
        }

        public int hashCode() {
            return (this.stepName.hashCode() * 31) + this.subPage.hashCode();
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        public String toString() {
            String str;
            InterfaceC3887b interfaceC3887b = this.subPage;
            if (Intrinsics.m30301c(interfaceC3887b, InterfaceC3887b.a.f16382a)) {
                str = "pending";
            } else if (Intrinsics.m30301c(interfaceC3887b, InterfaceC3887b.b.f16383a)) {
                str = "prompt";
            } else if (Intrinsics.m30301c(interfaceC3887b, InterfaceC3887b.c.f16384a)) {
                str = "review";
            } else {
                if (!Intrinsics.m30301c(interfaceC3887b, InterfaceC3887b.d.f16385a)) {
                    throw new C13944l();
                }
                str = "capture";
            }
            return super.toString() + "/documents/" + str;
        }
    }

    /* JADX INFO: renamed from: dr.i$c */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Ldr/i$c;", "Ldr/i;", BuildConfig.FLAVOR, "stepName", "Ldr/h;", "subPage", "<init>", "(Ljava/lang/String;Ldr/h;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ldr/h;", "getSubPage", "()Ldr/h;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class c extends AbstractC3894i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String stepName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC3893h subPage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String stepName, @NotNull InterfaceC3893h subPage) {
            super(null);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(subPage, "subPage");
            this.stepName = stepName;
            this.subPage = subPage;
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getStepName() {
            return this.stepName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return Intrinsics.m30301c(this.stepName, cVar.stepName) && Intrinsics.m30301c(this.subPage, cVar.subPage);
        }

        public int hashCode() {
            return (this.stepName.hashCode() * 31) + this.subPage.hashCode();
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        public String toString() {
            String str;
            InterfaceC3893h interfaceC3893h = this.subPage;
            if (Intrinsics.m30301c(interfaceC3893h, InterfaceC3893h.a.f16396a)) {
                str = "autoclassification-failure";
            } else if (Intrinsics.m30301c(interfaceC3893h, InterfaceC3893h.b.f16397a)) {
                str = "autoclassification-select";
            } else if (Intrinsics.m30301c(interfaceC3893h, InterfaceC3893h.h.f16403a)) {
                str = "select";
            } else if (Intrinsics.m30301c(interfaceC3893h, InterfaceC3893h.e.f16400a)) {
                str = "pending";
            } else if (interfaceC3893h instanceof InterfaceC3893h.Check) {
                str = ((InterfaceC3893h.Check) this.subPage).getPageIndex() + "/check";
            } else if (interfaceC3893h instanceof InterfaceC3893h.CheckUpload) {
                str = ((InterfaceC3893h.CheckUpload) this.subPage).getPageIndex() + "/check-upload";
            } else if (interfaceC3893h instanceof InterfaceC3893h.Prompt) {
                str = ((InterfaceC3893h.Prompt) this.subPage).getPageIndex() + "/prompt";
            } else if (interfaceC3893h instanceof InterfaceC3893h.TakePhoto) {
                str = ((InterfaceC3893h.TakePhoto) this.subPage).getPageIndex() + "/capture";
            } else {
                if (!Intrinsics.m30301c(interfaceC3893h, InterfaceC3893h.g.f16402a)) {
                    throw new C13944l();
                }
                str = "restart";
            }
            return super.toString() + "/government-id/" + str;
        }
    }

    /* JADX INFO: renamed from: dr.i$d */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m29992d2 = {"Ldr/i$d;", "Ldr/i;", BuildConfig.FLAVOR, "stepName", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class d extends AbstractC3894i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String stepName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String stepName) {
            super(null);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            this.stepName = stepName;
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getStepName() {
            return this.stepName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof d) && Intrinsics.m30301c(this.stepName, ((d) other).stepName);
        }

        public int hashCode() {
            return this.stepName.hashCode();
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        public String toString() {
            return super.toString() + "/scan-nfc";
        }
    }

    /* JADX INFO: renamed from: dr.i$e */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Ldr/i$e;", "Ldr/i;", BuildConfig.FLAVOR, "stepName", "Ldr/j;", "subPage", "<init>", "(Ljava/lang/String;Ldr/j;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ldr/j;", "getSubPage", "()Ldr/j;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class e extends AbstractC3894i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String stepName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC3895j subPage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String stepName, @NotNull InterfaceC3895j subPage) {
            super(null);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(subPage, "subPage");
            this.stepName = stepName;
            this.subPage = subPage;
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getStepName() {
            return this.stepName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof e)) {
                return false;
            }
            e eVar = (e) other;
            return Intrinsics.m30301c(this.stepName, eVar.stepName) && Intrinsics.m30301c(this.subPage, eVar.subPage);
        }

        public int hashCode() {
            return (this.stepName.hashCode() * 31) + this.subPage.hashCode();
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        public String toString() {
            String str;
            InterfaceC3895j interfaceC3895j = this.subPage;
            if (Intrinsics.m30301c(interfaceC3895j, InterfaceC3895j.b.f16416a)) {
                str = "finalize-video";
            } else if (Intrinsics.m30301c(interfaceC3895j, InterfaceC3895j.d.f16418a)) {
                str = "pending";
            } else if (Intrinsics.m30301c(interfaceC3895j, InterfaceC3895j.e.f16419a)) {
                str = "prompt";
            } else if (interfaceC3895j instanceof InterfaceC3895j.LeadInAnimation) {
                str = ((InterfaceC3895j.LeadInAnimation) this.subPage).getPose() + "/capture-lead-in-animation";
            } else if (interfaceC3895j instanceof InterfaceC3895j.TakePhoto) {
                str = ((InterfaceC3895j.TakePhoto) this.subPage).getPose() + "/capture";
            } else {
                if (!Intrinsics.m30301c(interfaceC3895j, InterfaceC3895j.a.f16415a)) {
                    throw new C13944l();
                }
                str = "check";
            }
            return super.toString() + "/selfie/" + str;
        }
    }

    /* JADX INFO: renamed from: dr.i$f */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m29992d2 = {"Ldr/i$f;", "Ldr/i;", BuildConfig.FLAVOR, "stepName", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class f extends AbstractC3894i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String stepName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull String stepName) {
            super(null);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            this.stepName = stepName;
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getStepName() {
            return this.stepName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof f) && Intrinsics.m30301c(this.stepName, ((f) other).stepName);
        }

        public int hashCode() {
            return this.stepName.hashCode();
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        public String toString() {
            return super.toString() + "/ui";
        }
    }

    /* JADX INFO: renamed from: dr.i$g */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m29992d2 = {"Ldr/i$g;", "Ldr/i;", BuildConfig.FLAVOR, "stepName", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class g extends AbstractC3894i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String stepName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull String stepName) {
            super(null);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            this.stepName = stepName;
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getStepName() {
            return this.stepName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof g) && Intrinsics.m30301c(this.stepName, ((g) other).stepName);
        }

        public int hashCode() {
            return this.stepName.hashCode();
        }

        @Override // p083dr.AbstractC3894i
        @NotNull
        public String toString() {
            return super.toString() + "/verify-with-persona/passkey-authentication";
        }
    }

    public /* synthetic */ AbstractC3894i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract String getStepName();

    @NotNull
    public String toString() {
        return "/inquiry";
    }

    public AbstractC3894i() {
    }
}
