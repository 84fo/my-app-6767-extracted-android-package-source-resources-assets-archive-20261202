package p358p5;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: p5.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C9916d0 {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"UnknownNullness"})
    public View f37290b;

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f37289a = new HashMap();

    /* JADX INFO: renamed from: c */
    public final ArrayList<AbstractC9941q> f37291c = new ArrayList<>();

    @Deprecated
    public C9916d0() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C9916d0)) {
            return false;
        }
        C9916d0 c9916d0 = (C9916d0) obj;
        return this.f37290b == c9916d0.f37290b && this.f37289a.equals(c9916d0.f37289a);
    }

    public int hashCode() {
        return (this.f37290b.hashCode() * 31) + this.f37289a.hashCode();
    }

    @NonNull
    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f37290b + "\n") + "    values:";
        for (String str2 : this.f37289a.keySet()) {
            str = str + "    " + str2 + ": " + this.f37289a.get(str2) + "\n";
        }
        return str;
    }

    public C9916d0(@NonNull View view) {
        this.f37290b = view;
    }
}
