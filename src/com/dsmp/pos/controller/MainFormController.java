package com.dsmp.pos.controller;

import com.dsmp.pos.env.StaticResource;
import javafx.scene.control.Label;

public class MainFormController {
    public Label DevelopedBy;
    public Label Version;

    public void initialize() {

        StaticResource staticResource = new StaticResource();
        DevelopedBy.setText(staticResource.getDEVELOPER());
        Version.setText(staticResource.getVERSION());

    }
}
