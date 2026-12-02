package p265l6;

import android.net.Uri;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: l6.j0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Landroid/net/Uri;", "Ll6/h0;", "b", "(Landroid/net/Uri;)Ll6/h0;", "a", "(Ll6/h0;)Landroid/net/Uri;", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7459j0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Uri m31110a(@NotNull C7455h0 c7455h0) {
        return Uri.parse(c7455h0.getData());
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C7455h0 m31111b(@NotNull Uri uri) {
        return C7457i0.m31088j(uri.toString(), null, 1, null);
    }
}
