package ch.supsi.fscli.frontend.controller;

public interface IApplicationInfoController {
    String getApplicationName();
    String getVersion();
    String getBuildTimestamp();
    String getDevelopersString();
}

