package p165h6;

import android.net.NetworkRequest;
import android.os.Build;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p583y5.EnumC13136x;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h6.u */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Ly5/x;", "Landroid/net/NetworkRequest;", "a", "(Ly5/x;)Landroid/net/NetworkRequest;", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6132u {

    /* JADX INFO: renamed from: h6.u$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23474a;

        static {
            int[] iArr = new int[EnumC13136x.values().length];
            try {
                iArr[EnumC13136x.METERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13136x.UNMETERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13136x.NOT_ROAMING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23474a = iArr;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final NetworkRequest m26697a(@NotNull EnumC13136x enumC13136x) {
        Intrinsics.checkNotNullParameter(enumC13136x, "<this>");
        if (enumC13136x == EnumC13136x.NOT_REQUIRED) {
            return null;
        }
        NetworkRequest.Builder builderRemoveCapability = new NetworkRequest.Builder().addCapability(12).addCapability(16).removeCapability(15).removeCapability(13);
        if (Build.VERSION.SDK_INT >= 30 && enumC13136x == EnumC13136x.TEMPORARILY_UNMETERED) {
            return builderRemoveCapability.addCapability(25).build();
        }
        int i10 = a.f23474a[enumC13136x.ordinal()];
        if (i10 == 1) {
            builderRemoveCapability = builderRemoveCapability.addTransportType(0);
        } else if (i10 == 2) {
            builderRemoveCapability = builderRemoveCapability.addCapability(11);
        } else if (i10 == 3) {
            builderRemoveCapability = builderRemoveCapability.addCapability(18);
        }
        return builderRemoveCapability.build();
    }
}
