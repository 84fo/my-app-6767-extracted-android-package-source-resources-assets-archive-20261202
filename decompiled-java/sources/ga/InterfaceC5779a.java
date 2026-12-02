package ga;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import p100ea.InterfaceC4142k;
import p306n9.InterfaceC8655e;

/* JADX INFO: renamed from: ga.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5779a extends InterfaceC8655e<InterfaceC5779a>, Parcelable {
    @NonNull
    /* JADX INFO: renamed from: Q1 */
    InterfaceC4142k mo9856Q1();

    @NonNull
    /* JADX INFO: renamed from: V0 */
    String mo9857V0();

    @NonNull
    String getDescription();

    @NonNull
    @KeepName
    @Deprecated
    String getIconImageUrl();

    @NonNull
    String getName();

    long getValue();

    @NonNull
    /* JADX INFO: renamed from: h */
    Uri mo9858h();

    boolean isVisible();

    @NonNull
    /* JADX INFO: renamed from: p3 */
    String mo9859p3();
}
