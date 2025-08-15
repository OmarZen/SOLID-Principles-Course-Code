namespace SRP.After
{
    public class TemplateManager
    {
        public string Load(string templateName) { return $"[TEMPLATE {templateName}] {{BODY}}"; }
        public void Update(string templateName, string html) { System.Console.WriteLine($"Update template {templateName} (simulated)"); }
    }
}
