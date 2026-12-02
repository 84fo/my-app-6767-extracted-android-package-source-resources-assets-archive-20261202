package p005a4;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: a4.d */
/* JADX INFO: loaded from: classes.dex */
public class C0069d {

    /* JADX INFO: renamed from: a4.d$a */
    public static class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public static Set<int[]> m156a() {
            return b.m157a();
        }
    }

    /* JADX INFO: renamed from: a4.d$b */
    public static class b {
        @NonNull
        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: a */
        public static Set<int[]> m157a() {
            try {
                Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
                if (objInvoke == null) {
                    return Collections.EMPTY_SET;
                }
                Set<int[]> set = (Set) objInvoke;
                Iterator<int[]> it = set.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof int[])) {
                        return Collections.EMPTY_SET;
                    }
                }
                return set;
            } catch (Throwable unused) {
                return Collections.EMPTY_SET;
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Set<int[]> m155a() {
        return Build.VERSION.SDK_INT >= 34 ? a.m156a() : b.m157a();
    }
}
