package de.check24.workshop

import org.gradle.api.DefaultTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction

class DemoTask extends DefaultTask {

    @Input
    String first

    @Input
    String second

    @OutputFile
    File outputFile

    @TaskAction
    void concat() {
        def result = "$first$second"
        outputFile.parentFile.mkdirs()
        outputFile.text = result
        println "✅ Ergebnis geschrieben: '${result}' in ${outputFile}"
    }
}

