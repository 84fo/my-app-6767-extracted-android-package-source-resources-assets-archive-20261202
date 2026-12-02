package p371q;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: renamed from: q.o */
/* JADX INFO: loaded from: classes.dex */
public class C10186o {
    /* JADX INFO: renamed from: a */
    public static InputConnection m40746a(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                if (parent instanceof InterfaceC10175i1) {
                    editorInfo.hintText = ((InterfaceC10175i1) parent).m40667a();
                    return inputConnection;
                }
            }
        }
        return inputConnection;
    }
}
