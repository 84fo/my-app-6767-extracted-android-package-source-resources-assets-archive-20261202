package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import p371q.InterfaceC10185n0;

/* JADX INFO: loaded from: classes.dex */
public class FitWindowsFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC10185n0 f1149a;

    public FitWindowsFrameLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        InterfaceC10185n0 interfaceC10185n0 = this.f1149a;
        if (interfaceC10185n0 != null) {
            interfaceC10185n0.m40745a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    public void setOnFitSystemWindowsListener(InterfaceC10185n0 interfaceC10185n0) {
        this.f1149a = interfaceC10185n0;
    }
}
