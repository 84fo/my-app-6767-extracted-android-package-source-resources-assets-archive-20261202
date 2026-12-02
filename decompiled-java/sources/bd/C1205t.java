package bd;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: bd.t */
/* JADX INFO: loaded from: classes2.dex */
public class C1205t {

    /* JADX INFO: renamed from: bd.t$a */
    public static class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public static Rect m6611a(@NonNull WindowManager windowManager) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Rect rect = new Rect();
            rect.right = point.x;
            rect.bottom = point.y;
            return rect;
        }
    }

    /* JADX INFO: renamed from: bd.t$b */
    public static class b {
        @NonNull
        /* JADX INFO: renamed from: a */
        public static Rect m6612a(@NonNull WindowManager windowManager) {
            return windowManager.getCurrentWindowMetrics().getBounds();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Rect m6610a(@NonNull Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        return Build.VERSION.SDK_INT >= 30 ? b.m6612a(windowManager) : a.m6611a(windowManager);
    }
}
