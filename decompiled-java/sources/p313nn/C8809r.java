package p313nn;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p115ew.InterfaceC4724f;
import p277ln.Snapshot;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.r */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Landroid/os/Parcelable;", "Lln/i;", "a", "(Landroid/os/Parcelable;)Lln/i;", "wf1-core-android"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8809r {

    /* JADX INFO: renamed from: nn.r$a */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lew/f;", "bufferedSink", BuildConfig.FLAVOR, "a", "(Lew/f;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class a extends AbstractC7267m implements Function1<InterfaceC4724f, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Parcelable f33577i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Parcelable parcelable) {
            super(1);
            this.f33577i = parcelable;
        }

        /* JADX INFO: renamed from: a */
        public final void m36192a(@NotNull InterfaceC4724f bufferedSink) {
            Intrinsics.checkNotNullParameter(bufferedSink, "bufferedSink");
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
            parcelObtain.writeParcelable(this.f33577i, 0);
            byte[] byteArray = parcelObtain.marshall();
            Intrinsics.checkNotNullExpressionValue(byteArray, "byteArray");
            bufferedSink.write(byteArray);
            parcelObtain.recycle();
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4724f interfaceC4724f) {
            m36192a(interfaceC4724f);
            return Unit.f28062a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Snapshot m36191a(@NotNull Parcelable parcelable) {
        Intrinsics.checkNotNullParameter(parcelable, "<this>");
        return Snapshot.INSTANCE.m31559c(new a(parcelable));
    }
}
