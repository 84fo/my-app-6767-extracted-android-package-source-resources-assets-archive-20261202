package p371q;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionBarContainer;

/* JADX INFO: renamed from: q.b */
/* JADX INFO: loaded from: classes.dex */
public class C10152b extends Drawable {

    /* JADX INFO: renamed from: a */
    public final ActionBarContainer f38142a;

    /* JADX INFO: renamed from: q.b$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m40506a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public C10152b(ActionBarContainer actionBarContainer) {
        this.f38142a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f38142a;
        if (actionBarContainer.f1030h) {
            Drawable drawable = actionBarContainer.f1029g;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f1027e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f38142a;
        Drawable drawable3 = actionBarContainer2.f1028f;
        if (drawable3 == null || !actionBarContainer2.f1031i) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        ActionBarContainer actionBarContainer = this.f38142a;
        if (actionBarContainer.f1030h) {
            if (actionBarContainer.f1029g != null) {
                a.m40506a(actionBarContainer.f1027e, outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f1027e;
            if (drawable != null) {
                a.m40506a(drawable, outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
