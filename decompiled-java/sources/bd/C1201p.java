package bd;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: bd.p */
/* JADX INFO: loaded from: classes2.dex */
public class C1201p {

    /* JADX INFO: renamed from: a */
    public static final Comparator<View> f5017a = new a();

    /* JADX INFO: renamed from: bd.p$a */
    public class a implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            return view.getTop() - view2.getTop();
        }
    }

    /* JADX INFO: renamed from: a */
    public static ActionMenuView m6586a(@NonNull Toolbar toolbar) {
        for (int i10 = 0; i10 < toolbar.getChildCount(); i10++) {
            View childAt = toolbar.getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static ImageView m6587b(@NonNull Toolbar toolbar, Drawable drawable) {
        ImageView imageView;
        Drawable drawable2;
        if (drawable == null) {
            return null;
        }
        for (int i10 = 0; i10 < toolbar.getChildCount(); i10++) {
            View childAt = toolbar.getChildAt(i10);
            if ((childAt instanceof ImageView) && (drawable2 = (imageView = (ImageView) childAt).getDrawable()) != null && drawable2.getConstantState() != null && drawable2.getConstantState().equals(drawable.getConstantState())) {
                return imageView;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static ImageView m6588c(@NonNull Toolbar toolbar) {
        return m6587b(toolbar, toolbar.getLogo());
    }

    /* JADX INFO: renamed from: d */
    public static ImageButton m6589d(@NonNull Toolbar toolbar) {
        Drawable navigationIcon = toolbar.getNavigationIcon();
        if (navigationIcon == null) {
            return null;
        }
        for (int i10 = 0; i10 < toolbar.getChildCount(); i10++) {
            View childAt = toolbar.getChildAt(i10);
            if (childAt instanceof ImageButton) {
                ImageButton imageButton = (ImageButton) childAt;
                if (imageButton.getDrawable() == navigationIcon) {
                    return imageButton;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static TextView m6590e(@NonNull Toolbar toolbar) {
        List<TextView> listM6591f = m6591f(toolbar, toolbar.getSubtitle());
        if (listM6591f.isEmpty()) {
            return null;
        }
        return (TextView) Collections.max(listM6591f, f5017a);
    }

    /* JADX INFO: renamed from: f */
    public static List<TextView> m6591f(@NonNull Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < toolbar.getChildCount(); i10++) {
            View childAt = toolbar.getChildAt(i10);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static TextView m6592g(@NonNull Toolbar toolbar) {
        List<TextView> listM6591f = m6591f(toolbar, toolbar.getTitle());
        if (listM6591f.isEmpty()) {
            return null;
        }
        return (TextView) Collections.min(listM6591f, f5017a);
    }
}
