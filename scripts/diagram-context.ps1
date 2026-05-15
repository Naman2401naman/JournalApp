Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

$repoRoot = Split-Path -Parent $PSScriptRoot
$outDir = Join-Path $repoRoot "docs"
$outFile = Join-Path $outDir "diagram-context.md"

New-Item -ItemType Directory -Force -Path $outDir | Out-Null

function Write-Section([System.Text.StringBuilder]$sb, [string]$title) {
  [void]$sb.AppendLine("## $title")
  [void]$sb.AppendLine()
}

function Add-FileHead([System.Text.StringBuilder]$sb, [string]$path, [int]$maxLines = 200) {
  if (-not (Test-Path $path)) { return }
  [void]$sb.AppendLine("### `"$path`" (head)")
  [void]$sb.AppendLine()
  [void]$sb.AppendLine('```')
  Get-Content -LiteralPath $path -TotalCount $maxLines | ForEach-Object { [void]$sb.AppendLine($_) }
  [void]$sb.AppendLine('```')
  [void]$sb.AppendLine()
}

function Add-FileList([System.Text.StringBuilder]$sb, [string]$base, [string]$pattern) {
  if (-not (Test-Path $base)) { return }
  [void]$sb.AppendLine('```text')
  Get-ChildItem -Path $base -Recurse -File -Filter $pattern |
    Sort-Object FullName |
    ForEach-Object {
      $rel = Resolve-Path -LiteralPath $_.FullName | ForEach-Object { $_.Path.Substring($repoRoot.Length).TrimStart('\','/') }
      [void]$sb.AppendLine($rel)
    }
  [void]$sb.AppendLine('```')
  [void]$sb.AppendLine()
}

function Add-Endpoints([System.Text.StringBuilder]$sb, [string]$controllersRoot) {
  if (-not (Test-Path $controllersRoot)) { return }

  $javaFiles = Get-ChildItem -Path $controllersRoot -Recurse -File -Filter "*.java" | Sort-Object FullName
  foreach ($file in $javaFiles) {
    $content = Get-Content -LiteralPath $file.FullName
    $rel = $file.FullName.Substring($repoRoot.Length).TrimStart('\','/')

    $hits = $content | Select-String -Pattern '@RequestMapping\(|@GetMapping\(|@PostMapping\(|@PutMapping\(|@DeleteMapping\(' -CaseSensitive
    if (-not $hits) { continue }

    [void]$sb.AppendLine("### Endpoints in `"$rel`"")
    [void]$sb.AppendLine()
    [void]$sb.AppendLine('```text')
    foreach ($h in $hits) {
      [void]$sb.AppendLine($h.Line.Trim())
    }
    [void]$sb.AppendLine('```')
    [void]$sb.AppendLine()
  }
}

$sb = New-Object System.Text.StringBuilder
[void]$sb.AppendLine("# Diagram context bundle")
[void]$sb.AppendLine()
[void]$sb.AppendLine("Generated: $(Get-Date -Format o)")
[void]$sb.AppendLine()

Write-Section $sb "Project metadata"
Add-FileHead $sb (Join-Path $repoRoot "pom.xml") 220
Add-FileHead $sb (Join-Path $repoRoot "src/main/resources/application.properties") 200

Write-Section $sb "Source inventory"
[void]$sb.AppendLine("### Java sources")
[void]$sb.AppendLine()
Add-FileList $sb (Join-Path $repoRoot "src/main/java") "*.java"

[void]$sb.AppendLine("### Frontend sources")
[void]$sb.AppendLine()
Add-FileList $sb (Join-Path $repoRoot "src/main/resources/static") "*.*"

Write-Section $sb "Key files (head)"
Add-FileHead $sb (Join-Path $repoRoot "src/main/java/com/example/journalApp/config/SecurityConfig.java") 220
Add-FileHead $sb (Join-Path $repoRoot "src/main/java/com/example/journalApp/controller/ApiExceptionHandler.java") 220
Add-FileHead $sb (Join-Path $repoRoot "src/main/resources/static/app.js") 260

Write-Section $sb "Controllers and endpoint annotations"
Add-Endpoints $sb (Join-Path $repoRoot "src/main/java/com/example/journalApp/controller")

Write-Section $sb "Entities and DTOs (head)"
Add-FileHead $sb (Join-Path $repoRoot "src/main/java/com/example/journalApp/entity/User.java") 220
Add-FileHead $sb (Join-Path $repoRoot "src/main/java/com/example/journalApp/entity/JournalEntry.java") 220
Add-FileHead $sb (Join-Path $repoRoot "src/main/java/com/example/journalApp/dto/CreateUserRequest.java") 220
Add-FileHead $sb (Join-Path $repoRoot "src/main/java/com/example/journalApp/dto/JournalEntryRequest.java") 220
Add-FileHead $sb (Join-Path $repoRoot "src/main/java/com/example/journalApp/dto/DashboardSummaryResponse.java") 260

[System.IO.File]::WriteAllText($outFile, $sb.ToString(), (New-Object System.Text.UTF8Encoding($false)))
Write-Host "Wrote $outFile"
