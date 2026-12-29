package com.example.demo;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.Representer;

public class ConfigLoader {

    public AppConfig load(String text) {
        Yaml yaml = new Yaml(new Constructor(AppConfig.class));
        return yaml.load(text);
    }

    public String dump(AppConfig config) {
        Representer representer = new Representer();
        representer.addClassTag(AppConfig.class, Tag.MAP);
        DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        return new Yaml(representer, options).dump(config);
    }
}
